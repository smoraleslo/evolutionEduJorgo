package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.CategoriaDeMadurez;

@Repository
public interface ICategoriaDeMadurezRepository extends JpaRepository<CategoriaDeMadurez, Long>{
    
    boolean existsByNombre(String nombre);

    @Query("SELECT c FROM CategoriaDeMadurez c WHERE CONCAT(c.nombre) LIKE %?1%")
	public List<CategoriaDeMadurez> findAll(String key);
}