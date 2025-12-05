package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.EnfoqueEvaluacion;

@Repository
public interface IEnfoqueEvaluacionRepository extends JpaRepository<EnfoqueEvaluacion, Long>{

    boolean existsByNombre(String nombre);

    @Query("SELECT e FROM EnfoqueEvaluacion e WHERE CONCAT(e.nombre) LIKE %?1%")
	public List<EnfoqueEvaluacion> findAll(String key);
}