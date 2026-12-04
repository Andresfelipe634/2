package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "nacimientos")
@Getter @Setter @NoArgsConstructor
public class Nacimientos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "parto_id", nullable = false)
    private Long partoId;

    @Column(name = "cria_bovino_id", nullable = false)
    private Long criaBovinoId;

    @Column(name = "sexo_cria", nullable = false, columnDefinition = "ENUM('Macho', 'Hembra')")
    private String sexoCria;

    @Column(name = "peso_nacimiento_kg", nullable = false, precision = 6, scale = 2)
    private java.math.BigDecimal pesoNacimientoKg;

    @Column(name = "vigor_cria", nullable = false, length = 50)
    private String vigorCria;

    @Column(name = "estado_cria", nullable = false, columnDefinition = "ENUM('Viviendo', 'Nacido Muerto', 'Fallecido Postparto')")
    private String estadoCria;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
