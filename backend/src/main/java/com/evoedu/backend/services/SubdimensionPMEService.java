package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.SubdimensionPMEDto;
import com.evoedu.backend.entities.SubdimensionPME;
import com.evoedu.backend.repositories.ISubdimensionPMERepository;


@Service
@Transactional
public class SubdimensionPMEService {

    @Autowired
    ISubdimensionPMERepository data;

    public List<SubdimensionPMEDto> findAll(String key){
        if(key != null) {
			List<SubdimensionPME> listE = (List<SubdimensionPME>) data.findAll(key);
			List<SubdimensionPMEDto> listDto = new ArrayList<>();
			for (SubdimensionPME e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<SubdimensionPME> listE = (List<SubdimensionPME>) data.findAll();
		List<SubdimensionPMEDto> listDto = new ArrayList<>();
		for (SubdimensionPME e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<SubdimensionPMEDto> findById(Long id){
        Optional<SubdimensionPME> oe = data.findById(id);
        SubdimensionPME e = oe.get();
        SubdimensionPMEDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public SubdimensionPMEDto save(SubdimensionPMEDto dto){
        SubdimensionPME e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(SubdimensionPMEDto dto){
        data.delete(dto.toEntity());
    }
}

