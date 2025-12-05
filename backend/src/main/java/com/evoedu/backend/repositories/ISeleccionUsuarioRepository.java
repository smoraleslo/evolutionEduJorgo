package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.SeleccionUsuario;

@Repository
public interface ISeleccionUsuarioRepository extends JpaRepository<SeleccionUsuario, Long>{
    
    @Query("SELECT s FROM SeleccionUsuario s WHERE  s.id = ?1")
	public List<SeleccionUsuario> findAll(String key);

}