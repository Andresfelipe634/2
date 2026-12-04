package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "controles_veterinarios")
@Getter @Setter @NoArgsConstructor
public class ControlesVeterinarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "bovino_id", nullable = false)
    private Long bovinoId;

    @Column(name = "fecha_control", nullable = false)
    private java.time.LocalDate fechaControl;

    @Column(name = "tipo_control", nullable = false, length = 50)
    private String tipoControl;

    @Column(name = "hallazgos_clinicos", nullable = false, columnDefinition = "TEXT")
    private String hallazgosClinicos;

    @Column(name = "recomendaciones", nullable = true, columnDefinition = "TEXT")
    private String recomendaciones;

    @Column(name = "veterinario_id", nullable = true)
    private Long veterinarioId;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
