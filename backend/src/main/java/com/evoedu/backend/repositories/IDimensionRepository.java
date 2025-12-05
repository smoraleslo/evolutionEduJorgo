package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.Dimension;

@Repository
public interface IDimensionRepository extends JpaRepository<Dimension, Long>{

    boolean existsByNombre(String nombre);
    
    @Query("SELECT d FROM Dimension d WHERE CONCAT(d.nombre) LIKE %?1%")
	public List<Dimension> findAll(String key);

}