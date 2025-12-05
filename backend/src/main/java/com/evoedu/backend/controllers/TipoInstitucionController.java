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

import com.evoedu.backend.dto.TipoInstitucionDto;
import com.evoedu.backend.services.TipoInstitucionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("tipo_institucion")
public class TipoInstitucionController {

    @Autowired
    private TipoInstitucionService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<TipoInstitucionDto> addTipoInstitucion(@Valid @NonNull @RequestBody TipoInstitucionDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<TipoInstitucionDto>>  getAllTipoInstituciones(String key) {
        List<TipoInstitucionDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<TipoInstitucionDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<TipoInstitucionDto> getTipoInstitucionById(@PathVariable("id") Long id) {
    	Optional<TipoInstitucionDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			TipoInstitucionDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<TipoInstitucionDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<TipoInstitucionDto> updateTipoInstitucionById(@Valid @NonNull @RequestBody TipoInstitucionDto dto) {
        Optional<TipoInstitucionDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<TipoInstitucionDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<TipoInstitucionDto> deleteTipoInstitucionById(@PathVariable("id") Long id) {
        Optional<TipoInstitucionDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	TipoInstitucionDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<TipoInstitucionDto>(HttpStatus.NO_CONTENT);
    }
}
