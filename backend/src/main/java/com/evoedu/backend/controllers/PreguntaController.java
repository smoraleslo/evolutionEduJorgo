package com.evoedu.backend.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.PreguntaDto;
import com.evoedu.backend.services.PreguntaService;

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
@RequestMapping("pregunta")
public class PreguntaController {

    @Autowired
    private PreguntaService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<PreguntaDto> addPregunta(@Valid @NonNull @RequestBody PreguntaDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<PreguntaDto>>  getAllPreguntaes(String key) {
        List<PreguntaDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<PreguntaDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<PreguntaDto> getPreguntaById(@PathVariable("id") Long id) {
    	Optional<PreguntaDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			PreguntaDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<PreguntaDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<PreguntaDto> updatePreguntaById(@Valid @NonNull @RequestBody PreguntaDto dto) {
        Optional<PreguntaDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<PreguntaDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<PreguntaDto> deletePreguntaById(@PathVariable("id") Long id) {
        Optional<PreguntaDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	PreguntaDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<PreguntaDto>(HttpStatus.NO_CONTENT);
    }
}