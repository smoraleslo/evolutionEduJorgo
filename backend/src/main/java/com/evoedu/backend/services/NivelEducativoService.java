package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.NivelEducativoDto;
import com.evoedu.backend.entities.NivelEducativo;
import com.evoedu.backend.repositories.INivelEducativoRepository;

@Service
@Transactional
public class NivelEducativoService {

    @Autowired
    INivelEducativoRepository data;

    public List<NivelEducativoDto> findAll(String key){
        if(key != null) {
			List<NivelEducativo> listE = (List<NivelEducativo>) data.findAll(key);
			List<NivelEducativoDto> listDto = new ArrayList<>();
			for (NivelEducativo e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<NivelEducativo> listE = (List<NivelEducativo>) data.findAll();
		List<NivelEducativoDto> listDto = new ArrayList<>();
		for (NivelEducativo e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<NivelEducativoDto> findById(Long id){
        Optional<NivelEducativo> oe = data.findById(id);
        NivelEducativo e = oe.get();
        NivelEducativoDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public NivelEducativoDto save(NivelEducativoDto dto){
        NivelEducativo e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(NivelEducativoDto dto){
        data.delete(dto.toEntity());
    }

}
