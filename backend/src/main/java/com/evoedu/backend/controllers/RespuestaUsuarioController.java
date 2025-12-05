package com.evoedu.backend.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.RespuestaUsuarioDto;
import com.evoedu.backend.services.RespuestaUsuarioService;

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
@RequestMapping("respuesta_usuario")
public class RespuestaUsuarioController {

    @Autowired
    private RespuestaUsuarioService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<RespuestaUsuarioDto> addRespuestaUsuario(@Valid @NonNull @RequestBody RespuestaUsuarioDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<RespuestaUsuarioDto>>  getAllRespuestaUsuarioes(String key) {
        List<RespuestaUsuarioDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<RespuestaUsuarioDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<RespuestaUsuarioDto> getRespuestaUsuarioById(@PathVariable("id") Long id) {
    	Optional<RespuestaUsuarioDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			RespuestaUsuarioDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<RespuestaUsuarioDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<RespuestaUsuarioDto> updateRespuestaUsuarioById(@Valid @NonNull @RequestBody RespuestaUsuarioDto dto) {
        Optional<RespuestaUsuarioDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<RespuestaUsuarioDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<RespuestaUsuarioDto> deleteRespuestaUsuarioById(@PathVariable("id") Long id) {
        Optional<RespuestaUsuarioDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	RespuestaUsuarioDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<RespuestaUsuarioDto>(HttpStatus.NO_CONTENT);
    }
}