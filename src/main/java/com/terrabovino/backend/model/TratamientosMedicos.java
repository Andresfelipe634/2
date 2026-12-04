package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tratamientos_medicos")
@Getter @Setter @NoArgsConstructor
public class TratamientosMedicos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "bovino_id", nullable = false)
    private Long bovinoId;

    @Column(name = "diagnostico", nullable = false, length = 150)
    private String diagnostico;

    @Column(name = "insumo_medicamento_id", nullable = true)
    private Long insumoMedicamentoId;

    @Column(name = "dosis", nullable = false, length = 50)
    private String dosis;

    @Column(name = "duracion_dias", nullable = false)
    private Integer duracionDias;

    @Column(name = "fecha_inicio", nullable = false)
    private java.time.LocalDate fechaInicio;

    @Column(name = "dias_retiro_leche", nullable = false)
    private Integer diasRetiroLeche;

    @Column(name = "dias_retiro_carne", nullable = false)
    private Integer diasRetiroCarne;

    @Column(name = "veterinario_id", nullable = true)
    private Long veterinarioId;

    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
