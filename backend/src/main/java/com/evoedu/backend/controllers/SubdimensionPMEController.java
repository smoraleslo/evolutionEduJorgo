package com.evoedu.backend.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.SubdimensionPMEDto;
import com.evoedu.backend.services.SubdimensionPMEService;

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
@RequestMapping("subdimension_pme")
public class SubdimensionPMEController {


    @Autowired
    private SubdimensionPMEService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<SubdimensionPMEDto> addSubdimensionPME(@Valid @NonNull @RequestBody SubdimensionPMEDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<SubdimensionPMEDto>>  getAllSubdimensionPMEes(String key) {
        List<SubdimensionPMEDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<SubdimensionPMEDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<SubdimensionPMEDto> getSubdimensionPMEById(@PathVariable("id") Long id) {
    	Optional<SubdimensionPMEDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			SubdimensionPMEDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<SubdimensionPMEDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<SubdimensionPMEDto> updateSubdimensionPMEById(@Valid @NonNull @RequestBody SubdimensionPMEDto dto) {
        Optional<SubdimensionPMEDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<SubdimensionPMEDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<SubdimensionPMEDto> deleteSubdimensionPMEById(@PathVariable("id") Long id) {
        Optional<SubdimensionPMEDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	SubdimensionPMEDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<SubdimensionPMEDto>(HttpStatus.NO_CONTENT);
    }
}