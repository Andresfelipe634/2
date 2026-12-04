package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "costos_veterinarios")
@Getter @Setter @NoArgsConstructor
public class CostosVeterinarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "finca_id", nullable = false)
    private Long fincaId;

    @Column(name = "bovino_id", nullable = true)
    private Long bovinoId;

    @Column(name = "concepto_servicio", nullable = false, length = 150)
    private String conceptoServicio;

    @Column(name = "veterinario_id", nullable = true)
    private Long veterinarioId;

    @Column(name = "fecha_servicio", nullable = false)
    private java.time.LocalDate fechaServicio;

    @Column(name = "costo_total", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal costoTotal;

    @Column(name = "factura_numero", nullable = true, length = 50)
    private String facturaNumero;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
