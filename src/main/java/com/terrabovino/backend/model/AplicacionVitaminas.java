package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "aplicacion_vitaminas")
@Getter @Setter @NoArgsConstructor
public class AplicacionVitaminas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "bovino_id", nullable = false)
    private Long bovinoId;

    @Column(name = "producto_vitamina", nullable = false, length = 100)
    private String productoVitamina;

    @Column(name = "dosis_ml", nullable = false, precision = 5, scale = 2)
    private java.math.BigDecimal dosisMl;

    @Column(name = "fecha_aplicacion", nullable = false)
    private java.time.LocalDate fechaAplicacion;

    @Column(name = "responsable_id", nullable = true)
    private Long responsableId;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
