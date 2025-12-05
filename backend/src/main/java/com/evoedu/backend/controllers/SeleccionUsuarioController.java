package com.evoedu.backend.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.SeleccionUsuarioDto;
import com.evoedu.backend.services.SeleccionUsuarioService;

import jakarta.validation.Valid;
import lombok.NonNull;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@RestController
@RequestMapping("seleccion_usuario")
public class SeleccionUsuarioController {

    @Autowired
    private SeleccionUsuarioService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<SeleccionUsuarioDto> addSeleccionUsuario(@Valid @NonNull @RequestBody SeleccionUsuarioDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<SeleccionUsuarioDto>>  getAllSeleccionUsuarioes(String key) {
        List<SeleccionUsuarioDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<SeleccionUsuarioDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<SeleccionUsuarioDto> getSeleccionUsuarioById(@PathVariable("id") Long id) {
    	Optional<SeleccionUsuarioDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			SeleccionUsuarioDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<SeleccionUsuarioDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<SeleccionUsuarioDto> updateSeleccionUsuarioById(@Valid @NonNull @RequestBody SeleccionUsuarioDto dto) {
        Optional<SeleccionUsuarioDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<SeleccionUsuarioDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<SeleccionUsuarioDto> deleteSeleccionUsuarioById(@PathVariable("id") Long id) {
        Optional<SeleccionUsuarioDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	SeleccionUsuarioDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<SeleccionUsuarioDto>(HttpStatus.NO_CONTENT);
    }
}