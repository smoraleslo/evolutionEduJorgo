package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.DimensionPME;

@Repository
public interface IDimensionPMERepository extends JpaRepository<DimensionPME, Long>{

    boolean existsByNombre(String nombre);
    
    @Query("SELECT d FROM DimensionPME d WHERE CONCAT(d.nombre) LIKE %?1%")
	public List<DimensionPME> findAll(String key);

}