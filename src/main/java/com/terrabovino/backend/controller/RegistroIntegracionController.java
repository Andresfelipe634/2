package com.terrabovino.backend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.regex.*;

@RestController
@RequestMapping("/api/v1/integracion-datos")
public class RegistroIntegracionController {
    public record Campo(String type, boolean required, boolean nullable, @com.fasterxml.jackson.annotation.JsonProperty("default") boolean defaulted, String fk) {}
    public record Tabla(String scope, boolean writable, Map<String, Campo> columns) {}
    public record Config(Map<String, Tabla> tables) {}
    private final JdbcTemplate db;
    private final Map<String, Tabla> tables;
    public RegistroIntegracionController(JdbcTemplate db, ObjectMapper mapper) throws java.io.IOException {
        this.db = db;
        try(var in = new ClassPathResource("db/integracion/registro-config.json").getInputStream()) {
            tables = mapper.readValue(in, Config.class).tables();
        }
    }
    @ExceptionHandler(ResponseStatusException.class)
    public org.springframework.http.ResponseEntity<Map<String,String>> error(ResponseStatusException ex) {
        return org.springframework.http.ResponseEntity.status(ex.getStatusCode()).body(Map.of("message",Objects.toString(ex.getReason(),"Operacion no disponible")));
    }
    private static ResponseStatusException bad(String msg) { return new ResponseStatusException(HttpStatus.BAD_REQUEST,msg); }
    private static ResponseStatusException forbidden() { return new ResponseStatusException(HttpStatus.FORBIDDEN,"Se requiere una finca asignada y acceso a sus registros"); }
    private Long finca(HttpServletRequest req) {
        var s=req.getSession(false);
        if(s==null || !(s.getAttribute("tbUsuarioId") instanceof Number n)) throw forbidden();
        var a=db.queryForList("SELECT finca_id FROM usuarios WHERE id=? AND estado='Activo'",n.longValue());
        if(a.size()!=1 || !(a.get(0).get("finca_id") instanceof Number f)) throw forbidden();
        return f.longValue();
    }
    private Tabla tabla(String t) { var x=tables.get(t); if(x==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND); return x; }
    private static String q(String s) { if(!s.matches("[a-z_]+")) throw new IllegalArgumentException("Identificador invalido"); return "`"+s+"`"; }
    private static final Map<String,String> CATALOGOS=Map.of(
        "fincas", "SELECT id,nombre AS etiqueta FROM fincas WHERE id=?",
        "bovinos", "SELECT id,CONCAT(numero_arete,' - ',COALESCE(nombre,'')) AS etiqueta,sexo FROM bovinos WHERE finca_id=? ORDER BY numero_arete",
        "lotes", "SELECT id,nombre AS etiqueta FROM lotes WHERE finca_id=? ORDER BY nombre",
        "potreros", "SELECT id,nombre AS etiqueta FROM potreros WHERE finca_id=? ORDER BY nombre",
        "usuarios", "SELECT id,nombre_completo AS etiqueta FROM usuarios WHERE finca_id=? AND estado='Activo' ORDER BY nombre_completo",
        "insumos", "SELECT id,CONCAT(codigo_insumo,' - ',nombre) AS etiqueta,categoria FROM insumos WHERE finca_id=? ORDER BY nombre",
        "maquinaria_equipos", "SELECT id,nombre_equipo AS etiqueta FROM maquinaria_equipos WHERE finca_id=? ORDER BY nombre_equipo",
        "partos", "SELECT p.id,CONCAT(b.numero_arete,' - ',p.fecha_parto) AS etiqueta FROM partos p JOIN bovinos b ON p.hembra_id=b.id WHERE b.finca_id=? ORDER BY p.fecha_parto DESC"
    );
    @GetMapping("/catalogo/{t}") public List<Map<String,Object>> catalogo(@PathVariable String t,HttpServletRequest req) {
        String query=CATALOGOS.get(t); if(query==null)throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return db.queryForList(query,finca(req));
    }
    @GetMapping("/registros/{t}") public List<Map<String,Object>> listar(@PathVariable String t,HttpServletRequest req) {
        var x=tabla(t); return db.queryForList("SELECT * FROM "+q(t)+" WHERE "+x.scope()+" ORDER BY id DESC LIMIT 200",finca(req));
    }
    private Object convertir(String k, Campo c, Object v) {
        if(v==null || String.valueOf(v).isBlank()) { if(c.required())throw bad("Campo obligatorio: "+k); return null; }
        String s=String.valueOf(v).trim(), t=c.type();
        try {
            if(t.equals("BIGINT")) { long n=Long.parseLong(s); if(n<=0)throw bad("Identificador invalido: "+k); return n; }
            if(t.equals("INT")) { int n=Integer.parseInt(s); if(n<0)throw bad("Valor negativo: "+k); return n; }
            if(t.equals("TINYINT(1)")) { if(s.equals("true")||s.equals("1"))return 1; if(s.equals("false")||s.equals("0"))return 0; throw bad("Valor booleano invalido: "+k); }
            if(t.startsWith("DECIMAL")) { var n=new BigDecimal(s); var a=Pattern.compile("\\d+").matcher(t); a.find();int precision=Integer.parseInt(a.group());a.find();int scale=Integer.parseInt(a.group()); if(n.scale()>scale||n.precision()-n.scale()>precision-scale || (n.signum()<0 && !k.equals("temperatura_c")))throw bad("Numero fuera de rango: "+k);return n; }
            if(t.equals("DATE"))return java.sql.Date.valueOf(LocalDate.parse(s));
            if(t.equals("TIMESTAMP"))return java.sql.Timestamp.valueOf(LocalDateTime.parse(s.length()==10?s+"T00:00":s));
            if(t.equals("TIME"))return java.sql.Time.valueOf(LocalTime.parse(s));
            if(t.startsWith("ENUM")) { var a=Pattern.compile("'([^']*)'").matcher(t); while(a.find())if(a.group(1).equals(s))return s; throw bad("Opcion invalida: "+k); }
            if(t.startsWith("VARCHAR")&&s.length()>Integer.parseInt(t.substring(8,t.length()-1)))throw bad("Texto demasiado largo: "+k);
            if(s.length()>16000)throw bad("Texto demasiado largo: "+k);return s;
        } catch(IllegalArgumentException | java.time.DateTimeException ex){throw bad("Formato invalido: "+k);}
    }
    @PostMapping("/registros/{t}") @ResponseStatus(HttpStatus.CREATED) @Transactional
    public Map<String,Object> crear(@PathVariable String t,@RequestBody Map<String,Object> body,HttpServletRequest req) {
        var x=tabla(t); if(!x.writable())throw forbidden(); Long f=finca(req);
        if(!x.columns().keySet().containsAll(body.keySet()))throw bad("Campo no permitido");
        var values=new LinkedHashMap<String,Object>();
        for(var e:x.columns().entrySet()) {
            String k=e.getKey(); Campo c=e.getValue(); Object raw=k.equals("finca_id")?f:body.get(k);
            if(raw==null||String.valueOf(raw).isBlank()) { if(c.required())throw bad("Campo obligatorio: "+k); continue; }
            Object v=convertir(k,c,raw);
            if(c.fk()!=null){String query=CATALOGOS.get(c.fk()); if(query==null)throw bad("Relacion no habilitada");var rows=db.queryForList(query,f);var match=rows.stream().filter(r->((Number)r.get("id")).longValue()==((Number)v).longValue()).findFirst();if(match.isEmpty())throw bad("Relacion fuera de la finca: "+k);var r=match.get();if(k.equals("hembra_id")||k.equals("madre_id")||k.equals("toro_id")){String sexo=k.equals("toro_id")?"Macho":"Hembra";if(!sexo.equalsIgnoreCase(String.valueOf(r.get("sexo"))))throw bad("Sexo no compatible: "+k);}if(k.equals("insumo_medicamento_id")&&!"Medicamentos".equals(r.get("categoria")))throw bad("Seleccione un medicamento");}
            values.put(k,v);
        }
        if(values.isEmpty())throw bad("No hay datos");
        String cols=String.join(",",values.keySet().stream().map(RegistroIntegracionController::q).toList());
        String params=String.join(",",Collections.nCopies(values.size(),"?"));
        try {db.update("INSERT INTO "+q(t)+" ("+cols+") VALUES ("+params+")",values.values().toArray());}
        catch(DataIntegrityViolationException ex){throw bad("Datos incompatibles, duplicados o relacion inexistente");}
        return Map.of("message","Registro almacenado");
    }
    @GetMapping("/registros/{t}/{id}")
    public Map<String,Object> obtener(@PathVariable String t,@PathVariable Long id,HttpServletRequest req) {
        var x=tabla(t); var rows=db.queryForList("SELECT * FROM "+q(t)+" WHERE id=? AND ("+x.scope()+")",id,finca(req));
        if(rows.isEmpty())throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Registro no encontrado");
        return rows.get(0);
    }
    // TODO: autorizar edicion y eliminacion segun permisos de negocio antes de habilitarlas.
}
