package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "registro_alimentacion")
@Getter @Setter @NoArgsConstructor
public class RegistroAlimentacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "finca_id", nullable = false)
    private Long fincaId;

    @Column(name = "lote_id", nullable = true)
    private Long loteId;

    @Column(name = "potrero_id", nullable = true)
    private Long potreroId;

    @Column(name = "insumo_id", nullable = false)
    private Long insumoId;

    @Column(name = "fecha_suministro", nullable = false)
    private java.time.LocalDate fechaSuministro;

    @Column(name = "cantidad_suministrada", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal cantidadSuministrada;

    @Column(name = "unidad_medida", nullable = false, length = 20)
    private String unidadMedida;

    @Column(name = "costo_total", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal costoTotal;

    @Column(name = "responsable_id", nullable = true)
    private Long responsableId;

    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
