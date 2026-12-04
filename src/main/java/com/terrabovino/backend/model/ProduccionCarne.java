package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "produccion_carne")
@Getter @Setter @NoArgsConstructor
public class ProduccionCarne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "bovino_id", nullable = false)
    private Long bovinoId;

    @Column(name = "lote_id", nullable = true)
    private Long loteId;

    @Column(name = "fecha_evaluacion", nullable = false)
    private java.time.LocalDate fechaEvaluacion;

    @Column(name = "peso_actual_kg", nullable = false, precision = 6, scale = 2)
    private java.math.BigDecimal pesoActualKg;

    @Column(name = "peso_objetivo_kg", nullable = false, precision = 6, scale = 2)
    private java.math.BigDecimal pesoObjetivoKg;

    @Column(name = "ganancia_media_diaria_g", nullable = false, precision = 6, scale = 2)
    private java.math.BigDecimal gananciaMediaDiariaG;

    @Column(name = "rendimiento_canal_estimado_pct", nullable = true, precision = 4, scale = 2)
    private java.math.BigDecimal rendimientoCanalEstimadoPct;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
