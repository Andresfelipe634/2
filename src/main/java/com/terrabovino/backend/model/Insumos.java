package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "insumos")
@Getter @Setter @NoArgsConstructor
public class Insumos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "finca_id", nullable = false)
    private Long fincaId;

    @Column(name = "codigo_insumo", nullable = false, length = 30)
    private String codigoInsumo;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "categoria", nullable = false, columnDefinition = "ENUM('Alimentos', 'Medicamentos', 'Vitaminas', 'Suplementos', 'Equipos')")
    private String categoria;

    @Column(name = "unidad_medida", nullable = false, length = 20)
    private String unidadMedida;

    @Column(name = "stock_actual", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal stockActual;

    @Column(name = "stock_minimo", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal stockMinimo;

    @Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal precioUnitario;

    @Column(name = "fecha_vencimiento", nullable = true)
    private java.time.LocalDate fechaVencimiento;

    @Column(name = "lote_fabricante", nullable = true, length = 50)
    private String loteFabricante;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime updatedAt;
}
