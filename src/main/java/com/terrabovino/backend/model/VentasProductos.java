package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ventas_productos")
@Getter @Setter @NoArgsConstructor
public class VentasProductos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;

    @Column(name = "producto", nullable = false, length = 100)
    private String producto;

    @Column(name = "fecha_venta", nullable = false)
    private java.time.LocalDate fechaVenta;

    @Column(name = "cantidad", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal cantidad;

    @Column(name = "unidad_medida", nullable = false, length = 20)
    private String unidadMedida;

    @Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal precioUnitario;

    @Column(name = "total_facturado", nullable = false, precision = 12, scale = 2)
    private java.math.BigDecimal totalFacturado;

    @Column(name = "estado_pago", nullable = false, columnDefinition = "ENUM('Pagado', 'Pendiente')")
    private String estadoPago;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
