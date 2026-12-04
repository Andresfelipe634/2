package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "gestion_documentos")
@Getter @Setter @NoArgsConstructor
public class GestionDocumentos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "finca_id", nullable = false)
    private Long fincaId;

    @Column(name = "titulo_documento", nullable = false, length = 100)
    private String tituloDocumento;

    @Column(name = "categoria", nullable = false, length = 50)
    private String categoria;

    @Column(name = "archivo_url", nullable = false, length = 255)
    private String archivoUrl;

    @Column(name = "fecha_carga", nullable = false, insertable = false, updatable = false)
    private java.time.LocalDateTime fechaCarga;

    @Column(name = "subido_por_id", nullable = true)
    private Long subidoPorId;
}
