package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "compras_insumos")
@Getter @Setter @NoArgsConstructor
public class ComprasInsumos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "proveedor_id", nullable = false)
    private Long proveedorId;

    @Column(name = "insumo_id", nullable = false)
    private Long insumoId;

    @Column(name = "fecha_compra", nullable = false)
    private java.time.LocalDate fechaCompra;

    @Column(name = "cantidad", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal cantidad;

    @Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal precioUnitario;

    @Column(name = "costo_total", nullable = false, precision = 12, scale = 2)
    private java.math.BigDecimal costoTotal;

    @Column(name = "numero_factura", nullable = false, length = 50)
    private String numeroFactura;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
