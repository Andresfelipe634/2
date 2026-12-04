# Auditoría estática TERRABOVINO

Tablas SQL: 58 (más dos vistas SQL). Entidades originales: 55. No se ejecutó Maven ni MySQL; ninguna tabla puede certificarse extremo a extremo.

## Clasificación original

Integración específica visible: actividades, bovinos, fincas, lotes, potreros, produccion_leche, usuarios. Roles se usa indirectamente en autenticación.

Integración genérica (consulta y creación): analisis_laboratorio, aplicacion_vitaminas, certificados_sanitarios, condiciones_climaticas, consumo_agua, controles_veterinarios, cuarentena, desparasitaciones, inseminaciones, insumos, mantenimiento_equipos, maquinaria_equipos, montas, otros_productos, partos, pesajes, registro_enfermedades, seguimiento_crecimiento, tratamientos_medicos, vacunaciones.

Integración genérica solo consulta: control_fertilidad, destetes, eventos_calendario, gestaciones, mortalidad, movimientos_ganado, nacimientos, produccion_carne, registro_alimentacion, rotaciones_potrero.

Sin integración genérica ni específica comprobada (backend y frontend pendientes): auditoria_sistema, centro_notificaciones, clientes, compras_ganado, compras_insumos, configuracion_sistema, copias_seguridad, costos_veterinarios, gestion_documentos, permisos, prestamo_reproductores, proveedores, registro_gastos, registro_ingresos, roles, roles_permisos, servicios_catalogo, sesiones_activas, solicitudes_servicio, ventas_ganado, ventas_productos.

## Límites y TODO

No se habilitan escrituras de movimientos, destetes, mortalidad, nacimientos, rotaciones ni alimentación sin definir efectos sobre inventario, estado animal y relaciones. No se exponen tablas de seguridad, auditoría o sesiones mediante CRUD genérico. Los tres modelos nuevos no tienen aún endpoints ni vistas conectadas. Los FK de estos modelos siguen el patrón de identificadores escalares; TODO validar relaciones en servicios. No se completó CRUD global. Revisar permisos por rol antes de ampliar escrituras.

Java: usar JDK 17 en Eclipse y Maven Update Project. El proyecto original ya contiene Lombok Data en Clave; la implementación explícita evita depender de generación para equals/hashCode, pero requiere recompilar. Mantener ddl-auto=validate. No se modifica SQL ni se borran datos.

## Archivos y líneas nuevas/modificadas

- `src/main/java/com/terrabovino/backend/controller/RegistroIntegracionController.java`: líneas 98-104
- `src/main/java/com/terrabovino/backend/model/Actividad.java`: líneas 34-34, 61-61
- `src/main/java/com/terrabovino/backend/model/Bovino.java`: líneas 39-39
- `src/main/java/com/terrabovino/backend/model/PrestamoReproductores.java`: nuevo
- `src/main/java/com/terrabovino/backend/model/RolesPermisos.java`: líneas 33-39
- `src/main/java/com/terrabovino/backend/model/ServiciosCatalogo.java`: nuevo
- `src/main/java/com/terrabovino/backend/model/SolicitudesServicio.java`: nuevo
- `src/main/java/com/terrabovino/backend/repository/PrestamoReproductoresRepository.java`: nuevo
- `src/main/java/com/terrabovino/backend/repository/ServiciosCatalogoRepository.java`: nuevo
- `src/main/java/com/terrabovino/backend/repository/SolicitudesServicioRepository.java`: nuevo
- `src/main/resources/db/integracion/registro-config.json`: líneas 259-259, 520-520, 582-582, 1242-1242
- `src/main/resources/static/js/app.js`: líneas 51-51, 67-68

## Instalación
Extraer sobre una copia del proyecto, refrescar Eclipse (F5), Maven > Update Project, Project > Clean, ejecutar con JDK 17. Verificar login, consultas y creación de los cuatro módulos habilitados en una base de pruebas. TODO ejecutar mvn clean test y pruebas HTTP con MySQL real.