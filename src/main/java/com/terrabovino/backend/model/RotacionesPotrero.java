package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "rotaciones_potrero")
@Getter @Setter @NoArgsConstructor
public class RotacionesPotrero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "potrero_id", nullable = false)
    private Long potreroId;

    @Column(name = "lote_id", nullable = false)
    private Long loteId;

    @Column(name = "fecha_entrada", nullable = false)
    private java.time.LocalDate fechaEntrada;

    @Column(name = "fecha_salida_programada", nullable = false)
    private java.time.LocalDate fechaSalidaProgramada;

    @Column(name = "fecha_salida_real", nullable = true)
    private java.time.LocalDate fechaSalidaReal;

    @Column(name = "dias_ocupacion", nullable = true)
    private Integer diasOcupacion;

    @Column(name = "dias_descanso_requeridos", nullable = false)
    private Integer diasDescansoRequeridos;

    @Column(name = "estado_pasto_entrada", nullable = false, length = 50)
    private String estadoPastoEntrada;

    @Column(name = "estado_pasto_salida", nullable = true, length = 50)
    private String estadoPastoSalida;

    @Column(name = "responsable_id", nullable = true)
    private Long responsableId;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
