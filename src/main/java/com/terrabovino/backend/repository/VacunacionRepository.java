package com.terrabovino.backend.repository;
import com.terrabovino.backend.model.Vacunacion;
import org.springframework.data.jpa.repository.JpaRepository;
public interface VacunacionRepository extends JpaRepository<Vacunacion, Long> {}
