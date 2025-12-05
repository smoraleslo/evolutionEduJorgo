package com.evoedu.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.evoedu.backend.entities.PuntajeDimension;

@Repository
public interface IPuntajeDimensionRepository extends JpaRepository<PuntajeDimension, Long>{
    @Query("SELECT p FROM PuntajeDimension p WHERE CONCAT(p.puntaje) LIKE %?1%")
	public List<PuntajeDimension> findAll(String key);
}