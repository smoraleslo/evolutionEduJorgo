package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.Cargo;

@Repository
public interface ICargoRepository extends JpaRepository<Cargo, Long>{
    
    boolean existsByNombre(String nombre);

    @Query("SELECT n FROM Cargo n WHERE n.nombre LIKE %?1%")
	public List<Cargo> findAll(String key);

}