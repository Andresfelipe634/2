package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "montas")
@Getter @Setter @NoArgsConstructor
public class Montas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "hembra_id", nullable = false)
    private Long hembraId;

    @Column(name = "toro_id", nullable = false)
    private Long toroId;

    @Column(name = "fecha_monta", nullable = false)
    private java.time.LocalDate fechaMonta;

    @Column(name = "tipo_monta", nullable = false, columnDefinition = "ENUM('Directa', 'Controlada')")
    private String tipoMonta;

    @Column(name = "responsable_id", nullable = true)
    private Long responsableId;

    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
