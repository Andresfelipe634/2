package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "prestamo_reproductores")
@Getter @Setter @NoArgsConstructor
public class PrestamoReproductores {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "toro_id", nullable = false)
    private Long toroId;

    @Column(name = "modalidad_prestamo", nullable = false, columnDefinition = "ENUM('Alquiler Diario', 'Por Servicio', 'Convenio Cria')")
    private String modalidadPrestamo;

    @Column(name = "numero_hembras_aprox", nullable = false)
    private Integer numeroHembrasAprox;

    @Column(name = "fecha_inicio", nullable = false)
    private java.time.LocalDate fechaInicio;

    @Column(name = "fecha_fin", nullable = false)
    private java.time.LocalDate fechaFin;

    @Column(name = "guia_movilizacion", nullable = false, length = 50)
    private String guiaMovilizacion;

    @Column(name = "condiciones_acordadas", nullable = true, columnDefinition = "TEXT")
    private String condicionesAcordadas;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;

}
