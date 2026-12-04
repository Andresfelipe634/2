package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "eventos_calendario")
@Getter @Setter @NoArgsConstructor
public class EventosCalendario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "finca_id", nullable = false)
    private Long fincaId;

    @Column(name = "tipo_evento", nullable = false, length = 50)
    private String tipoEvento;

    @Column(name = "titulo", nullable = false, length = 100)
    private String titulo;

    @Column(name = "fecha_evento", nullable = false)
    private java.time.LocalDateTime fechaEvento;

    @Column(name = "bovino_id", nullable = true)
    private Long bovinoId;

    @Column(name = "lote_id", nullable = true)
    private Long loteId;

    @Column(name = "responsable_id", nullable = true)
    private Long responsableId;

    @Column(name = "estado_recordatorio", nullable = false, length = 20)
    private String estadoRecordatorio;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
