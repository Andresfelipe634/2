package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sesiones_activas")
@Getter @Setter @NoArgsConstructor
public class SesionesActivas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;

    @Column(name = "ip_origen", nullable = false, length = 45)
    private String ipOrigen;

    @Column(name = "dispositivo_navegador", nullable = false, length = 255)
    private String dispositivoNavegador;

    @Column(name = "fecha_inicio_sesion", nullable = false, insertable = false, updatable = false)
    private java.time.LocalDateTime fechaInicioSesion;

    @Column(name = "ultima_actividad", nullable = false, insertable = false, updatable = false)
    private java.time.LocalDateTime ultimaActividad;

    @Column(name = "estado_sesion", nullable = false, columnDefinition = "ENUM('Activa', 'Cerrada', 'Expirada')")
    private String estadoSesion;
}
