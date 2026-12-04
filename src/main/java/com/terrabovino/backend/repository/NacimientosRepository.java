package com.terrabovino.backend.repository;
import com.terrabovino.backend.model.Nacimientos;
import org.springframework.data.jpa.repository.JpaRepository;
public interface NacimientosRepository extends JpaRepository<Nacimientos, Long> {}
