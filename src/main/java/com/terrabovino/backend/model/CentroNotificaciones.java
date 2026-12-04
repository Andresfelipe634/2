package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "centro_notificaciones")
@Getter @Setter @NoArgsConstructor
public class CentroNotificaciones {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;

    @Column(name = "titulo", nullable = false, length = 100)
    private String titulo;

    @Column(name = "mensaje", nullable = false, columnDefinition = "TEXT")
    private String mensaje;

    @Column(name = "tipo_alerta", nullable = false, columnDefinition = "ENUM('Informativa', 'Advertencia', 'Critica', 'Exito')")
    private String tipoAlerta;

    @Column(name = "leida", nullable = false)
    private Boolean leida;

    @Column(name = "fecha_envio", nullable = false, insertable = false, updatable = false)
    private java.time.LocalDateTime fechaEnvio;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
