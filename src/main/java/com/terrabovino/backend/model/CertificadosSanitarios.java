package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "certificados_sanitarios")
@Getter @Setter @NoArgsConstructor
public class CertificadosSanitarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "bovino_id", nullable = false)
    private Long bovinoId;

    @Column(name = "numero_certificado", nullable = false, length = 50)
    private String numeroCertificado;

    @Column(name = "entidad_emisora", nullable = false, length = 100)
    private String entidadEmisora;

    @Column(name = "fecha_emision", nullable = false)
    private java.time.LocalDate fechaEmision;

    @Column(name = "fecha_vencimiento", nullable = false)
    private java.time.LocalDate fechaVencimiento;

    @Column(name = "finalidad", nullable = false, length = 100)
    private String finalidad;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
