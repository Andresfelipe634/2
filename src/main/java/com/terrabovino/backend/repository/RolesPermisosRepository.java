package com.terrabovino.backend.repository;
import com.terrabovino.backend.model.RolesPermisos;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RolesPermisosRepository extends JpaRepository<RolesPermisos, RolesPermisos.Clave> {}
