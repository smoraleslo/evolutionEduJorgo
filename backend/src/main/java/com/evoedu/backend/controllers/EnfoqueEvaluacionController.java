package com.evoedu.backend.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.EnfoqueEvaluacionDto;
import com.evoedu.backend.services.EnfoqueEvaluacionService;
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
@RequestMapping("enfoque_evaluacion")
public class EnfoqueEvaluacionController {

    @Autowired
    private EnfoqueEvaluacionService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<EnfoqueEvaluacionDto> addEnfoqueEvaluacion(@Valid @NonNull @RequestBody EnfoqueEvaluacionDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<EnfoqueEvaluacionDto>>  getAllEnfoqueEvaluaciones(String key) {
        List<EnfoqueEvaluacionDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<EnfoqueEvaluacionDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<EnfoqueEvaluacionDto> getEnfoqueEvaluacionById(@PathVariable("id") Long id) {
    	Optional<EnfoqueEvaluacionDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			EnfoqueEvaluacionDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<EnfoqueEvaluacionDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<EnfoqueEvaluacionDto> updateEnfoqueEvaluacionById(@Valid @NonNull @RequestBody EnfoqueEvaluacionDto dto) {
        Optional<EnfoqueEvaluacionDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<EnfoqueEvaluacionDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<EnfoqueEvaluacionDto> deleteEnfoqueEvaluacionById(@PathVariable("id") Long id) {
        Optional<EnfoqueEvaluacionDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	EnfoqueEvaluacionDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<EnfoqueEvaluacionDto>(HttpStatus.NO_CONTENT);
    }
}