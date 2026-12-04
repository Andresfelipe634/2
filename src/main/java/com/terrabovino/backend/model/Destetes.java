package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "destetes")
@Getter @Setter @NoArgsConstructor
public class Destetes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "bovino_id", nullable = false)
    private Long bovinoId;

    @Column(name = "madre_id", nullable = true)
    private Long madreId;

    @Column(name = "fecha_destete", nullable = false)
    private java.time.LocalDate fechaDestete;

    @Column(name = "peso_destete_kg", nullable = false, precision = 6, scale = 2)
    private java.math.BigDecimal pesoDesteteKg;

    @Column(name = "edad_meses", nullable = false)
    private Integer edadMeses;

    @Column(name = "lote_destino_id", nullable = true)
    private Long loteDestinoId;

    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
