package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "otros_productos")
@Getter @Setter @NoArgsConstructor
public class OtrosProductos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "finca_id", nullable = false)
    private Long fincaId;

    @Column(name = "producto_nombre", nullable = false, length = 100)
    private String productoNombre;

    @Column(name = "fecha_recoleccion", nullable = false)
    private java.time.LocalDate fechaRecoleccion;

    @Column(name = "cantidad", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal cantidad;

    @Column(name = "unidad_medida", nullable = false, length = 20)
    private String unidadMedida;

    @Column(name = "destino_uso", nullable = false, length = 100)
    private String destinoUso;

    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
