package com.example.demo.repository;

import com.example.demo.model.Encuesta;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EncuestaRepository extends JpaRepository<Encuesta, String> {
    List<Encuesta> findByEventoId(Long eventoId);
}