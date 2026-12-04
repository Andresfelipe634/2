package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "registro_gastos")
@Getter @Setter @NoArgsConstructor
public class RegistroGastos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "finca_id", nullable = false)
    private Long fincaId;

    @Column(name = "concepto", nullable = false, length = 150)
    private String concepto;

    @Column(name = "categoria", nullable = false, columnDefinition = "ENUM('Alimentacion', 'Sanidad', 'Nomina', 'Mantenimiento', 'Servicios Publicos', 'Otros')")
    private String categoria;

    @Column(name = "fecha_gasto", nullable = false)
    private java.time.LocalDate fechaGasto;

    @Column(name = "monto", nullable = false, precision = 12, scale = 2)
    private java.math.BigDecimal monto;

    @Column(name = "proveedor_id", nullable = true)
    private Long proveedorId;

    @Column(name = "metodo_pago", nullable = false, length = 50)
    private String metodoPago;

    @Column(name = "referencia_comprobante", nullable = true, length = 50)
    private String referenciaComprobante;

    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
