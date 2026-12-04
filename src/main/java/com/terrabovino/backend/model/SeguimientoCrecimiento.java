package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "seguimiento_crecimiento")
@Getter @Setter @NoArgsConstructor
public class SeguimientoCrecimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "bovino_id", nullable = false)
    private Long bovinoId;

    @Column(name = "fecha_evaluacion", nullable = false)
    private java.time.LocalDate fechaEvaluacion;

    @Column(name = "altura_cruz_cm", nullable = false, precision = 5, scale = 2)
    private java.math.BigDecimal alturaCruzCm;

    @Column(name = "perimetro_toracico_cm", nullable = false, precision = 5, scale = 2)
    private java.math.BigDecimal perimetroToracicoCm;

    @Column(name = "peso_estimado_kg", nullable = false, precision = 6, scale = 2)
    private java.math.BigDecimal pesoEstimadoKg;

    @Column(name = "evaluador_id", nullable = true)
    private Long evaluadorId;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
