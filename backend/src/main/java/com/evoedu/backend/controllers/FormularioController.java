package com.evoedu.backend.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.FormularioDto;
import com.evoedu.backend.services.FormularioService;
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
@RequestMapping("formulario")
public class FormularioController {

    @Autowired
    private FormularioService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<FormularioDto> addFormulario(@Valid @NonNull @RequestBody FormularioDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<FormularioDto>>  getAllFormularioes(String key) {
        List<FormularioDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<FormularioDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<FormularioDto> getFormularioById(@PathVariable("id") Long id) {
    	Optional<FormularioDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			FormularioDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<FormularioDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<FormularioDto> updateFormularioById(@Valid @NonNull @RequestBody FormularioDto dto) {
        Optional<FormularioDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<FormularioDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<FormularioDto> deleteFormularioById(@PathVariable("id") Long id) {
        Optional<FormularioDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	FormularioDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<FormularioDto>(HttpStatus.NO_CONTENT);
    }
}