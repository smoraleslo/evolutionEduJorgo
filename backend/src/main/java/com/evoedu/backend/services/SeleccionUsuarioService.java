package com.evoedu.backend.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.evoedu.backend.dto.FormularioDto;
import com.evoedu.backend.dto.SeleccionUsuarioDto;
import com.evoedu.backend.dto.UserFormResponseDto;
import com.evoedu.backend.entities.SeleccionUsuario;
import com.evoedu.backend.repositories.ISeleccionUsuarioRepository;

@Service
@Transactional
public class SeleccionUsuarioService {

    @Autowired
    ISeleccionUsuarioRepository data;


    public List<SeleccionUsuarioDto> findAll(String key){
        if(key != null) {
			List<SeleccionUsuario> listE = (List<SeleccionUsuario>) data.findAll(key);
			List<SeleccionUsuarioDto> listDto = new ArrayList<>();
			for (SeleccionUsuario e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<SeleccionUsuario> listE = (List<SeleccionUsuario>) data.findAll();
		List<SeleccionUsuarioDto> listDto = new ArrayList<>();
		for (SeleccionUsuario e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<SeleccionUsuarioDto> findById(Long id){
        Optional<SeleccionUsuario> oe = data.findById(id);
        SeleccionUsuario e = oe.get();
        SeleccionUsuarioDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public SeleccionUsuarioDto save(SeleccionUsuarioDto dto){
        SeleccionUsuario e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(SeleccionUsuarioDto dto){
        data.delete(dto.toEntity());
    }

    public void saveSeleccionesUsuarioFormulario(UserFormResponseDto userFormResponseDto, FormularioDto formulario) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveSeleccionesUsuarioFormulario'");
    }
}
