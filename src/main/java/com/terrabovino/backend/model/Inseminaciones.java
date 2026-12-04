package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "inseminaciones")
@Getter @Setter @NoArgsConstructor
public class Inseminaciones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "hembra_id", nullable = false)
    private Long hembraId;

    @Column(name = "codigo_pajilla_toro", nullable = false, length = 50)
    private String codigoPajillaToro;

    @Column(name = "raza_toro", nullable = false, length = 50)
    private String razaToro;

    @Column(name = "fecha_inseminacion", nullable = false)
    private java.time.LocalDate fechaInseminacion;

    @Column(name = "tecnico_inseminador_id", nullable = true)
    private Long tecnicoInseminadorId;

    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
