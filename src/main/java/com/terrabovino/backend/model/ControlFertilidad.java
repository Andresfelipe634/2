package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "control_fertilidad")
@Getter @Setter @NoArgsConstructor
public class ControlFertilidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "hembra_id", nullable = false)
    private Long hembraId;

    @Column(name = "fecha_evaluacion", nullable = false)
    private java.time.LocalDate fechaEvaluacion;

    @Column(name = "condicion_uterina", nullable = false, length = 100)
    private String condicionUterina;

    @Column(name = "estado_ovario", nullable = false, length = 100)
    private String estadoOvario;

    @Column(name = "apta_reproduccion", nullable = false)
    private Boolean aptaReproduccion;

    @Column(name = "veterinario_id", nullable = true)
    private Long veterinarioId;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
