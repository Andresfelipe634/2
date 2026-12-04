package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ventas_ganado")
@Getter @Setter @NoArgsConstructor
public class VentasGanado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;

    @Column(name = "fecha_salida", nullable = false)
    private java.time.LocalDate fechaSalida;

    @Column(name = "cantidad_cabezas", nullable = false)
    private Integer cantidadCabezas;

    @Column(name = "peso_bascula_kg", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal pesoBasculaKg;

    @Column(name = "precio_pactado_kg", nullable = false, precision = 10, scale = 2)
    private java.math.BigDecimal precioPactadoKg;

    @Column(name = "valor_total_liquidado", nullable = false, precision = 12, scale = 2)
    private java.math.BigDecimal valorTotalLiquidado;

    @Column(name = "guia_sanitaria_ica", nullable = false, length = 50)
    private String guiaSanitariaIca;

    @Column(name = "estado_pago", nullable = false, columnDefinition = "ENUM('Pagado', 'Pendiente')")
    private String estadoPago;

    @Column(name = "vendedor_id", nullable = true)
    private Long vendedorId;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
