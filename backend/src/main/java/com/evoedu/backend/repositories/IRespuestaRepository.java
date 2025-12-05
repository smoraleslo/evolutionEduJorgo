package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.Respuesta;

@Repository
public interface IRespuestaRepository extends JpaRepository<Respuesta, Long>{

    boolean existsByEnunciado(String enunciado);
    
    @Query("SELECT r FROM Respuesta r WHERE CONCAT (r.enunciado, r.puntaje )LIKE %?1%")
	public List<Respuesta> findAll(String key);

}