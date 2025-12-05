package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.Subdimension;

@Repository
public interface ISubdimensionRepository extends JpaRepository<Subdimension, Long>{

    boolean existsByNombre(String nombre);
    
    @Query("SELECT s FROM Subdimension s WHERE s.nombre LIKE %?1%")
	public List<Subdimension> findAll(String key);

}