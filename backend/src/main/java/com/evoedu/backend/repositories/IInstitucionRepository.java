package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.Institucion;

@Repository
public interface IInstitucionRepository extends JpaRepository<Institucion, String>{
    @Query("SELECT i FROM Institucion i WHERE CONCAT(i.rbd, i.nombre, i.estado) LIKE %?1%")
	public List<Institucion> findAll(String key);
}
