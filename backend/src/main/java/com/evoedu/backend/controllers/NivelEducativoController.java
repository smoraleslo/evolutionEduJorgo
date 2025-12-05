package com.evoedu.backend.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.evoedu.backend.dto.NivelEducativoDto;
import com.evoedu.backend.services.NivelEducativoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("nivel_educativo")
public class NivelEducativoController {

    @Autowired
    private NivelEducativoService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<NivelEducativoDto> addNivelEducativo(@Valid @NonNull @RequestBody NivelEducativoDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<NivelEducativoDto>>  getAllNivelEducativoes(String key) {
        List<NivelEducativoDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<NivelEducativoDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<NivelEducativoDto> getNivelEducativoById(@PathVariable("id") Long id) {
    	Optional<NivelEducativoDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			NivelEducativoDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<NivelEducativoDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<NivelEducativoDto> updateNivelEducativoById(@Valid @NonNull @RequestBody NivelEducativoDto dto) {
        Optional<NivelEducativoDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<NivelEducativoDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<NivelEducativoDto> deleteNivelEducativoById(@PathVariable("id") Long id) {
        Optional<NivelEducativoDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	NivelEducativoDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<NivelEducativoDto>(HttpStatus.NO_CONTENT);
    }
}
