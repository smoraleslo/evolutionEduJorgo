package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.TipoInstitucion;

@Repository
public interface ITipoInstitucionRepository extends JpaRepository<TipoInstitucion, Long>{

    boolean existsByNombre(String nombre);
    
    @Query("SELECT t FROM TipoInstitucion t WHERE t.nombre LIKE %?1%")
	public List<TipoInstitucion> findAll(String key);

}
