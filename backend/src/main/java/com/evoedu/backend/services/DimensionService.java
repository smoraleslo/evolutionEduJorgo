package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.DimensionDto;
import com.evoedu.backend.entities.Dimension;
import com.evoedu.backend.repositories.IDimensionRepository;

@Service
@Transactional
public class DimensionService {

    @Autowired
    IDimensionRepository data;

    public List<DimensionDto> findAll(String key){
        if(key != null) {
			List<Dimension> listE = (List<Dimension>) data.findAll(key);
			List<DimensionDto> listDto = new ArrayList<>();
			for (Dimension e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<Dimension> listE = (List<Dimension>) data.findAll();
		List<DimensionDto> listDto = new ArrayList<>();
		for (Dimension e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<DimensionDto> findById(Long id){
        Optional<Dimension> oe = data.findById(id);
        Dimension e = oe.get();
        DimensionDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public DimensionDto save(DimensionDto dto){
        Dimension e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(DimensionDto dto){
        data.delete(dto.toEntity());
    }
}