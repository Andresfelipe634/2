package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "consumo_agua")
@Getter @Setter @NoArgsConstructor
public class ConsumoAgua {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "finca_id", nullable = false)
    private Long fincaId;

    @Column(name = "potrero_id", nullable = true)
    private Long potreroId;

    @Column(name = "lote_id", nullable = true)
    private Long loteId;

    @Column(name = "fecha_registro", nullable = false)
    private java.time.LocalDate fechaRegistro;

    @Column(name = "lectura_medidor_m3", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal lecturaMedidorM3;

    @Column(name = "consumo_diario_litros", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal consumoDiarioLitros;

    @Column(name = "calidad_agua", nullable = false, length = 50)
    private String calidadAgua;

    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
