package com.terrabovino.backend.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "roles_permisos")
@IdClass(RolesPermisos.Clave.class)
@Getter @Setter @NoArgsConstructor
public class RolesPermisos {
    @Id
    @Column(name = "rol_id", nullable = false)
    private Long rolId;

    @Id
    @Column(name = "permiso_id", nullable = false)
    private Long permisoId;

    @Column(name = "consultar", nullable = false)
    private Boolean consultar;

    @Column(name = "registrar", nullable = false)
    private Boolean registrar;

    @Column(name = "editar", nullable = false)
    private Boolean editar;

    @Column(name = "aprobar_exportar", nullable = false)
    private Boolean aprobarExportar;

    @lombok.Getter @lombok.Setter @lombok.NoArgsConstructor @lombok.AllArgsConstructor
    public static class Clave implements java.io.Serializable { private Long rolId; private Long permisoId;
        @Override public boolean equals(Object obj) {
            return obj instanceof Clave other && java.util.Objects.equals(rolId, other.rolId) && java.util.Objects.equals(permisoId, other.permisoId);
        }
        @Override public int hashCode() { return java.util.Objects.hash(rolId, permisoId); }
    }
}
