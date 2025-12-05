package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.RespuestaUsuario;

@Repository
public interface IRespuestaUsuarioRepository extends JpaRepository<RespuestaUsuario, Long>{
    
    @Query("SELECT r FROM RespuestaUsuario r WHERE FUNCTION('YEAR', r.fecha) = ?1")
	public List<RespuestaUsuario> findAll(String key);

}
