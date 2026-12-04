package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "solicitudes_servicio")
@Getter @Setter @NoArgsConstructor
public class SolicitudesServicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "finca_id", nullable = false)
    private Long fincaId;

    @Column(name = "servicio_id", nullable = false)
    private Long servicioId;

    @Column(name = "lote_id", nullable = true)
    private Long loteId;

    @Column(name = "prioridad", nullable = false, columnDefinition = "ENUM('Baja', 'Normal', 'Alta', 'Urgente')")
    private String prioridad;

    @Column(name = "fecha_solicitada", nullable = false)
    private java.time.LocalDate fechaSolicitada;

    @Column(name = "franja_horaria", nullable = false, length = 50)
    private String franjaHoraria;

    @Column(name = "profesional_asignado_id", nullable = true)
    private Long profesionalAsignadoId;

    @Column(name = "estado_solicitud", nullable = false, columnDefinition = "ENUM('Solicitada', 'Asignada', 'En Proceso', 'Finalizada', 'Cancelada')")
    private String estadoSolicitud;

    @Column(name = "notas", nullable = true, columnDefinition = "TEXT")
    private String notas;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;

}
