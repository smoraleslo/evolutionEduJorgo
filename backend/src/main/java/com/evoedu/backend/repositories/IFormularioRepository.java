package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.Formulario;

@Repository
public interface IFormularioRepository extends JpaRepository<Formulario, Long>{

    boolean existsById(Long id);

    @Query("SELECT f FROM Formulario f WHERE CONCAT(f.activa) LIKE %?1%")
	public List<Formulario> findAll(String key);
}