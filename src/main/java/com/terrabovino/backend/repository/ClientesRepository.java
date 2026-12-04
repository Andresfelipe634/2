package com.terrabovino.backend.repository;
import com.terrabovino.backend.model.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClientesRepository extends JpaRepository<Clientes, Long> {}
