package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.SubdimensionPME;

@Repository
public interface ISubdimensionPMERepository extends JpaRepository<SubdimensionPME, Long>{

    boolean existsByNombre(String nombre);
    
    @Query("SELECT s FROM SubdimensionPME s WHERE s.nombre LIKE %?1%")
	public List<SubdimensionPME> findAll(String key);

}