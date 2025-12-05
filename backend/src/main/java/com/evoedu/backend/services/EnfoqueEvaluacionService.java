package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.EnfoqueEvaluacionDto;
import com.evoedu.backend.entities.EnfoqueEvaluacion;
import com.evoedu.backend.repositories.IEnfoqueEvaluacionRepository;

@Service
@Transactional
public class EnfoqueEvaluacionService {

    @Autowired
    IEnfoqueEvaluacionRepository data;

    public List<EnfoqueEvaluacionDto> findAll(String key){
        if(key != null) {
			List<EnfoqueEvaluacion> listE = (List<EnfoqueEvaluacion>) data.findAll(key);
			List<EnfoqueEvaluacionDto> listDto = new ArrayList<>();
			for (EnfoqueEvaluacion e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<EnfoqueEvaluacion> listE = (List<EnfoqueEvaluacion>) data.findAll();
		List<EnfoqueEvaluacionDto> listDto = new ArrayList<>();
		for (EnfoqueEvaluacion e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<EnfoqueEvaluacionDto> findById(Long id){
        Optional<EnfoqueEvaluacion> oe = data.findById(id);
        EnfoqueEvaluacion e = oe.get();
        EnfoqueEvaluacionDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public EnfoqueEvaluacionDto save(EnfoqueEvaluacionDto dto){
        EnfoqueEvaluacion e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(EnfoqueEvaluacionDto dto){
        data.delete(dto.toEntity());
    }

}