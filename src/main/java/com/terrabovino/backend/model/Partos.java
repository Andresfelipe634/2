package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "partos")
@Getter @Setter @NoArgsConstructor
public class Partos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "hembra_id", nullable = false)
    private Long hembraId;

    @Column(name = "fecha_parto", nullable = false)
    private java.time.LocalDate fechaParto;

    @Column(name = "tipo_parto", nullable = false, columnDefinition = "ENUM('Eutocico', 'Distocico', 'Cesarea')")
    private String tipoParto;

    @Column(name = "numero_crias", nullable = false)
    private Integer numeroCrias;

    @Column(name = "condicion_madre", nullable = false, length = 50)
    private String condicionMadre;

    @Column(name = "asistencia_veterinaria", nullable = false)
    private Boolean asistenciaVeterinaria;

    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
