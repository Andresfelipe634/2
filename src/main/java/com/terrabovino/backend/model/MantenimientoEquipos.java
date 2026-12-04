package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "mantenimiento_equipos")
@Getter @Setter @NoArgsConstructor
public class MantenimientoEquipos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "equipo_id", nullable = false)
    private Long equipoId;

    @Column(name = "tipo_mantenimiento", nullable = false, columnDefinition = "ENUM('Preventivo', 'Correctivo')")
    private String tipoMantenimiento;

    @Column(name = "fecha_mantenimiento", nullable = false)
    private java.time.LocalDate fechaMantenimiento;

    @Column(name = "descripcion_trabajo", nullable = false, columnDefinition = "TEXT")
    private String descripcionTrabajo;

    @Column(name = "costo_mantenimiento", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal costoMantenimiento;

    @Column(name = "tecnico_responsable", nullable = false, length = 100)
    private String tecnicoResponsable;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
