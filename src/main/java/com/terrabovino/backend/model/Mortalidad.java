package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "mortalidad")
@Getter @Setter @NoArgsConstructor
public class Mortalidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "bovino_id", nullable = false)
    private Long bovinoId;

    @Column(name = "fecha_muerte", nullable = false)
    private java.time.LocalDate fechaMuerte;

    @Column(name = "causa_principal", nullable = false, length = 100)
    private String causaPrincipal;

    @Column(name = "diagnostico_veterinario", nullable = true, columnDefinition = "TEXT")
    private String diagnosticoVeterinario;

    @Column(name = "acta_disposicion_url", nullable = true, length = 255)
    private String actaDisposicionUrl;

    @Column(name = "responsable_id", nullable = true)
    private Long responsableId;

    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
