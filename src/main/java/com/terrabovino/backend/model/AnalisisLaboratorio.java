package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "analisis_laboratorio")
@Getter @Setter @NoArgsConstructor
public class AnalisisLaboratorio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "bovino_id", nullable = false)
    private Long bovinoId;

    @Column(name = "tipo_analisis", nullable = false, length = 100)
    private String tipoAnalisis;

    @Column(name = "fecha_muestreo", nullable = false)
    private java.time.LocalDate fechaMuestreo;

    @Column(name = "laboratorio_nombre", nullable = false, length = 100)
    private String laboratorioNombre;

    @Column(name = "resultado_diagnostico", nullable = false, columnDefinition = "TEXT")
    private String resultadoDiagnostico;

    @Column(name = "archivo_resultado_url", nullable = true, length = 255)
    private String archivoResultadoUrl;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
