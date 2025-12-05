package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.InstitucionDto;
import com.evoedu.backend.entities.Institucion;
import com.evoedu.backend.repositories.IInstitucionRepository;

@Service
@Transactional
public class InstitucionService {

    @Autowired
    IInstitucionRepository data;

    public List<InstitucionDto> findAll(String key){
        if(key != null) {
			List<Institucion> listE = (List<Institucion>) data.findAll(key);
			List<InstitucionDto> listDto = new ArrayList<>();
			for (Institucion e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<Institucion> listE = (List<Institucion>) data.findAll();
		List<InstitucionDto> listDto = new ArrayList<>();
		for (Institucion e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public List<InstitucionDto> findApproves(){
        return data.findAll().stream()                    
            .filter(e -> Boolean.TRUE.equals(e.getEstado()))
            .map(Institucion::toDto)                    
            .collect(Collectors.toList());              
    }
    public Optional<InstitucionDto> findById(String rbd){
        Optional<Institucion> oe = data.findById(rbd);
        Institucion e = oe.get();
        InstitucionDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public InstitucionDto save(InstitucionDto dto){
        Institucion e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(InstitucionDto dto){
        data.delete(dto.toEntity());
    }

    public List<InstitucionDto> findPending() {
        return data.findAll().stream()                    
            .filter(e -> e.getEstado() == null) 
            .map(Institucion::toDto)                    
            .collect(Collectors.toList());       
    }

    public void aprobarInstitucion(String rbd) {
        Optional<Institucion> oInstitucion = data.findById(rbd);
        Institucion i = oInstitucion.get();
        i.setEstado(true);
        data.save(i);
    }
    
}
 