package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "copias_seguridad")
@Getter @Setter @NoArgsConstructor
public class CopiasSeguridad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "nombre_archivo", nullable = false, length = 150)
    private String nombreArchivo;

    @Column(name = "tamano_mb", nullable = false, precision = 8, scale = 2)
    private java.math.BigDecimal tamanoMb;

    @Column(name = "fecha_generacion", nullable = false, insertable = false, updatable = false)
    private java.time.LocalDateTime fechaGeneracion;

    @Column(name = "tipo_copia", nullable = false, columnDefinition = "ENUM('Automatica', 'Manual')")
    private String tipoCopia;

    @Column(name = "estado", nullable = false, columnDefinition = "ENUM('Exitosa', 'Fallida', 'En Proceso')")
    private String estado;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
