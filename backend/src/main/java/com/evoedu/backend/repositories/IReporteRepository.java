package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.Reporte;

@Repository
public interface IReporteRepository extends JpaRepository<Reporte, Long>{
    
    @Query("SELECT r FROM Reporte r WHERE FUNCTION('YEAR', r.fecha) = ?1")
	public List<Reporte> findAll(String key);

}


