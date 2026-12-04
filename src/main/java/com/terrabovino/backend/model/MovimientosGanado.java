package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "movimientos_ganado")
@Getter @Setter @NoArgsConstructor
public class MovimientosGanado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "bovino_id", nullable = false)
    private Long bovinoId;

    @Column(name = "tipo_movimiento", nullable = false, length = 50)
    private String tipoMovimiento;

    @Column(name = "potrero_origen_id", nullable = true)
    private Long potreroOrigenId;

    @Column(name = "potrero_destino_id", nullable = true)
    private Long potreroDestinoId;

    @Column(name = "lote_origen_id", nullable = true)
    private Long loteOrigenId;

    @Column(name = "lote_destino_id", nullable = true)
    private Long loteDestinoId;

    @Column(name = "fecha_movimiento", nullable = false)
    private java.time.LocalDateTime fechaMovimiento;

    @Column(name = "motivo", nullable = false, length = 255)
    private String motivo;

    @Column(name = "responsable_id", nullable = true)
    private Long responsableId;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
