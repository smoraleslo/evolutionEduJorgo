package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.RespuestaDto;
import com.evoedu.backend.entities.Respuesta;
import com.evoedu.backend.repositories.IRespuestaRepository;

@Service
@Transactional
public class RespuestaService {

    @Autowired
    IRespuestaRepository data;

    public List<RespuestaDto> findAll(String key){
        if(key != null) {
			List<Respuesta> listE = (List<Respuesta>) data.findAll(key);
			List<RespuestaDto> listDto = new ArrayList<>();
			for (Respuesta e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<Respuesta> listE = (List<Respuesta>) data.findAll();
		List<RespuestaDto> listDto = new ArrayList<>();
		for (Respuesta e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<RespuestaDto> findById(Long id){
        Optional<Respuesta> oe = data.findById(id);
        Respuesta e = oe.get();
        RespuestaDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public RespuestaDto save(RespuestaDto dto){
        Respuesta e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(RespuestaDto dto){
        data.delete(dto.toEntity());
    }
}