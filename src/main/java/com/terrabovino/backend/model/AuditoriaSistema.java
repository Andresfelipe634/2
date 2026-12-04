package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "auditoria_sistema")
@Getter @Setter @NoArgsConstructor
public class AuditoriaSistema {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "usuario_id", nullable = true)
    private Long usuarioId;

    @Column(name = "fecha_hora", nullable = false, insertable = false, updatable = false)
    private java.time.LocalDateTime fechaHora;

    @Column(name = "evento", nullable = false, length = 100)
    private String evento;

    @Column(name = "modulo", nullable = false, length = 50)
    private String modulo;

    @Column(name = "origen_ip", nullable = true, length = 45)
    private String origenIp;

    @Column(name = "detalles", nullable = true, columnDefinition = "TEXT")
    private String detalles;
}
