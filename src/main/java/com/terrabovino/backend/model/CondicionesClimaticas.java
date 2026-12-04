package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "condiciones_climaticas")
@Getter @Setter @NoArgsConstructor
public class CondicionesClimaticas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "finca_id", nullable = false)
    private Long fincaId;

    @Column(name = "fecha_registro", nullable = false)
    private java.time.LocalDate fechaRegistro;

    @Column(name = "temperatura_c", nullable = false, precision = 4, scale = 1)
    private java.math.BigDecimal temperaturaC;

    @Column(name = "precipitacion_mm", nullable = false, precision = 5, scale = 1)
    private java.math.BigDecimal precipitacionMm;

    @Column(name = "humedad_relativa_pct", nullable = true, precision = 4, scale = 1)
    private java.math.BigDecimal humedadRelativaPct;

    @Column(name = "velocidad_viento_kmh", nullable = true, precision = 4, scale = 1)
    private java.math.BigDecimal velocidadVientoKmh;

    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
