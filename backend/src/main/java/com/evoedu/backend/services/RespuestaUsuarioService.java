package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.RespuestaUsuarioDto;
import com.evoedu.backend.entities.RespuestaUsuario;
import com.evoedu.backend.repositories.IRespuestaUsuarioRepository;

@Service
@Transactional
public class RespuestaUsuarioService {

    @Autowired
    IRespuestaUsuarioRepository data;


    public List<RespuestaUsuarioDto> findAll(String key){
        if(key != null) {
			List<RespuestaUsuario> listE = (List<RespuestaUsuario>) data.findAll(key);
			List<RespuestaUsuarioDto> listDto = new ArrayList<>();
			for (RespuestaUsuario e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<RespuestaUsuario> listE = (List<RespuestaUsuario>) data.findAll();
		List<RespuestaUsuarioDto> listDto = new ArrayList<>();
		for (RespuestaUsuario e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<RespuestaUsuarioDto> findById(Long id){
        Optional<RespuestaUsuario> oe = data.findById(id);
        RespuestaUsuario e = oe.get();
        RespuestaUsuarioDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public RespuestaUsuarioDto save(RespuestaUsuarioDto dto){
        RespuestaUsuario e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(RespuestaUsuarioDto dto){
        data.delete(dto.toEntity());
    }
}