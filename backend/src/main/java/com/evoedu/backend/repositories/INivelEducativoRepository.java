package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.NivelEducativo;

@Repository
public interface INivelEducativoRepository extends JpaRepository<NivelEducativo, Long>{
    
    boolean existsByNombre(String nombre);

    @Query("SELECT n FROM NivelEducativo n WHERE n.nombre LIKE %?1%")
	public List<NivelEducativo> findAll(String key);

}
