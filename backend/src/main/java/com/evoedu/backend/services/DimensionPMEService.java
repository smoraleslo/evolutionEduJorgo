package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.DimensionPMEDto;
import com.evoedu.backend.entities.DimensionPME;
import com.evoedu.backend.repositories.IDimensionPMERepository;

@Service
@Transactional
public class DimensionPMEService {

    @Autowired
    IDimensionPMERepository data;

    public List<DimensionPMEDto> findAll(String key){
        if(key != null) {
			List<DimensionPME> listE = (List<DimensionPME>) data.findAll(key);
			List<DimensionPMEDto> listDto = new ArrayList<>();
			for (DimensionPME e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<DimensionPME> listE = (List<DimensionPME>) data.findAll();
		List<DimensionPMEDto> listDto = new ArrayList<>();
		for (DimensionPME e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<DimensionPMEDto> findById(Long id){
        Optional<DimensionPME> oe = data.findById(id);
        DimensionPME e = oe.get();
        DimensionPMEDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public DimensionPMEDto save(DimensionPMEDto dto){
        DimensionPME e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(DimensionPMEDto dto){
        data.delete(dto.toEntity());
    }
}