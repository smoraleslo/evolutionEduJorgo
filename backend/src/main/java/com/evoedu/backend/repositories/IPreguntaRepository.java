package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.Pregunta;

@Repository
public interface IPreguntaRepository extends JpaRepository<Pregunta, Long>{

    boolean existsByEnunciado(String enunciado);
    
    @Query("SELECT p FROM Pregunta p WHERE CONCAT(p.enunciado, p.activa) LIKE %?1%")
	public List<Pregunta> findAll(String key);

}
