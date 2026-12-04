package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cuarentena")
@Getter @Setter @NoArgsConstructor
public class Cuarentena {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "bovino_id", nullable = false)
    private Long bovinoId;

    @Column(name = "fecha_ingreso", nullable = false)
    private java.time.LocalDate fechaIngreso;

    @Column(name = "fecha_salida_prevista", nullable = false)
    private java.time.LocalDate fechaSalidaPrevista;

    @Column(name = "fecha_salida_real", nullable = true)
    private java.time.LocalDate fechaSalidaReal;

    @Column(name = "motivo_cuarentena", nullable = false, length = 150)
    private String motivoCuarentena;

    @Column(name = "estado_sanitario", nullable = false, length = 50)
    private String estadoSanitario;

    @Column(name = "responsable_id", nullable = true)
    private Long responsableId;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
