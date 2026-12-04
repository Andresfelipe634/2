package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "registro_enfermedades")
@Getter @Setter @NoArgsConstructor
public class RegistroEnfermedades {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "bovino_id", nullable = false)
    private Long bovinoId;

    @Column(name = "enfermedad_nombre", nullable = false, length = 100)
    private String enfermedadNombre;

    @Column(name = "fecha_deteccion", nullable = false)
    private java.time.LocalDate fechaDeteccion;

    @Column(name = "severidad", nullable = false, columnDefinition = "ENUM('Leve', 'Moderada', 'Grave', 'Critica')")
    private String severidad;

    @Column(name = "requiere_aislamiento", nullable = false)
    private Boolean requiereAislamiento;

    @Column(name = "signos_clinicos", nullable = false, columnDefinition = "TEXT")
    private String signosClinicos;

    @Column(name = "reportado_por_id", nullable = true)
    private Long reportadoPorId;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
