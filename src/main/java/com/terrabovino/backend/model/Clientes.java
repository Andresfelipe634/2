package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "clientes")
@Getter @Setter @NoArgsConstructor
public class Clientes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "nombre_razon_social", nullable = false, length = 150)
    private String nombreRazonSocial;

    @Column(name = "nit_cedula", nullable = false, length = 30)
    private String nitCedula;

    @Column(name = "telefono", nullable = true, length = 20)
    private String telefono;

    @Column(name = "correo", nullable = true, length = 100)
    private String correo;

    @Column(name = "direccion", nullable = true, length = 150)
    private String direccion;

    @Column(name = "municipio", nullable = false, length = 100)
    private String municipio;

    @Column(name = "tipo_cliente", nullable = false, columnDefinition = "ENUM('Frigorifico', 'Ganadero', 'Particular', 'Empresa')")
    private String tipoCliente;

    @Column(name = "created_at", nullable = true, insertable = false, updatable = false)
    private java.time.LocalDateTime createdAt;
}
