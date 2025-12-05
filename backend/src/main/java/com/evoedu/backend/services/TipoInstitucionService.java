package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.TipoInstitucionDto;
import com.evoedu.backend.entities.TipoInstitucion;
import com.evoedu.backend.repositories.ITipoInstitucionRepository;

@Service
@Transactional
public class TipoInstitucionService {

    @Autowired
    ITipoInstitucionRepository data;

    public List<TipoInstitucionDto> findAll(String key){
        if(key != null) {
			List<TipoInstitucion> listE = (List<TipoInstitucion>) data.findAll(key);
			List<TipoInstitucionDto> listDto = new ArrayList<>();
			for (TipoInstitucion e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<TipoInstitucion> listE = (List<TipoInstitucion>) data.findAll();
		List<TipoInstitucionDto> listDto = new ArrayList<>();
		for (TipoInstitucion e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<TipoInstitucionDto> findById(Long id){
        Optional<TipoInstitucion> oe = data.findById(id);
        TipoInstitucion e = oe.get();
        TipoInstitucionDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public TipoInstitucionDto save(TipoInstitucionDto dto){
        TipoInstitucion e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(TipoInstitucionDto dto){
        data.delete(dto.toEntity());
    }
}
