package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "compras_ganado")
@Getter @Setter @NoArgsConstructor
public class ComprasGanado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "proveedor_id", nullable = false)
    private Long proveedorId;

    @Column(name = "fecha_compra", nullable = false)
    private java.time.LocalDate fechaCompra;

    @Column(name = "cantidad_cabezas", nullable = false)
    private Integer cantidadCabezas;

    @Column(name = "peso_total_kg", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal pesoTotalKg;

    @Column(name = "precio_por_kg", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal precioPorKg;

    @Column(name = "valor_total", nullable = false, precision = 12, scale = 2)
    private java.math.BigDecimal valorTotal;

    @Column(name = "guia_sanitaria_ica", nullable = false, length = 50)
    private String guiaSanitariaIca;

    @Column(name = "comprador_id", nullable = true)
    private Long compradorId;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
