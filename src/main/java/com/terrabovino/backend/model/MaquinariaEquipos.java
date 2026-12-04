package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "maquinaria_equipos")
@Getter @Setter @NoArgsConstructor
public class MaquinariaEquipos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "finca_id", nullable = false)
    private Long fincaId;

    @Column(name = "nombre_equipo", nullable = false, length = 100)
    private String nombreEquipo;

    @Column(name = "marca_modelo", nullable = false, length = 100)
    private String marcaModelo;

    @Column(name = "numero_serie", nullable = true, length = 50)
    private String numeroSerie;

    @Column(name = "fecha_adquisicion", nullable = false)
    private java.time.LocalDate fechaAdquisicion;

    @Column(name = "estado_operativo", nullable = false, columnDefinition = "ENUM('Operativo', 'En Mantenimiento', 'Fuera de Servicio')")
    private String estadoOperativo;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
