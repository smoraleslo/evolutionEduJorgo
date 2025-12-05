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

import com.evoedu.backend.dto.RespuestaDto;
import com.evoedu.backend.services.RespuestaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("respuesta")
public class RespuestaController {

    @Autowired
    private RespuestaService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<RespuestaDto> addRespuesta(@Valid @NonNull @RequestBody RespuestaDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<RespuestaDto>>  getAllRespuestaes(String key) {
        List<RespuestaDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<RespuestaDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }


    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<RespuestaDto> getRespuestaById(@PathVariable("id") Long id) {
    	Optional<RespuestaDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			RespuestaDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<RespuestaDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<RespuestaDto> updateRespuestaById(@Valid @NonNull @RequestBody RespuestaDto dto) {
        Optional<RespuestaDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<RespuestaDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<RespuestaDto> deleteRespuestaById(@PathVariable("id") Long id) {
        Optional<RespuestaDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	RespuestaDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<RespuestaDto>(HttpStatus.NO_CONTENT);
    }
}