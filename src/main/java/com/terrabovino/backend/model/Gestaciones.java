package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "gestaciones")
@Getter @Setter @NoArgsConstructor
public class Gestaciones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "hembra_id", nullable = false)
    private Long hembraId;

    @Column(name = "fecha_confirmacion", nullable = false)
    private java.time.LocalDate fechaConfirmacion;

    @Column(name = "metodo_diagnostico", nullable = false, columnDefinition = "ENUM('Palpacion', 'Ecografia', 'Analisis Sanguineo')")
    private String metodoDiagnostico;

    @Column(name = "dias_gestacion_estimados", nullable = false)
    private Integer diasGestacionEstimados;

    @Column(name = "fecha_probable_parto", nullable = false)
    private java.time.LocalDate fechaProbableParto;

    @Column(name = "veterinario_id", nullable = true)
    private Long veterinarioId;

    @Column(name = "estado_gestacion", nullable = false, columnDefinition = "ENUM('En Curso', 'Parto Normal', 'Aborto', 'Interrumpida')")
    private String estadoGestacion;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
