package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.SubdimensionDto;
import com.evoedu.backend.entities.Subdimension;
import com.evoedu.backend.repositories.ISubdimensionRepository;

@Service
@Transactional
public class SubdimensionService {

    @Autowired
    ISubdimensionRepository data;

    public List<SubdimensionDto> findAll(String key){
        if(key != null) {
			List<Subdimension> listE = (List<Subdimension>) data.findAll(key);
			List<SubdimensionDto> listDto = new ArrayList<>();
			for (Subdimension e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<Subdimension> listE = (List<Subdimension>) data.findAll();
		List<SubdimensionDto> listDto = new ArrayList<>();
		for (Subdimension e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<SubdimensionDto> findById(Long id){
        Optional<Subdimension> oe = data.findById(id);
        Subdimension e = oe.get();
        SubdimensionDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public SubdimensionDto save(SubdimensionDto dto){
        Subdimension e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(SubdimensionDto dto){
        data.delete(dto.toEntity());
    }
}

