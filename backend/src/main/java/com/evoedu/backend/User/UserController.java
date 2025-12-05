package com.evoedu.backend.User;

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

import jakarta.validation.Valid;

@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    private UserService service;


	@ResponseBody
	@PostMapping("/REST")
	public ResponseEntity<UserDto> addUser(@Valid @NonNull @RequestBody UserDto dto) {
		return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
    }

    @ResponseBody
	@GetMapping("/REST")
    public ResponseEntity<List<UserDto>>  getAllUsers(String key) {
        List<UserDto> lista =  service.findAll(key);
		if ( lista.isEmpty()){
			 return new ResponseEntity<List<UserDto>>(HttpStatus.NO_CONTENT); 
		}
		return new ResponseEntity<>(lista, HttpStatus.OK);
    }

    

    @ResponseBody
	@GetMapping("/REST/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable("id") Long id) {
    	Optional<UserDto> oDto = service.findById(id);
		if (oDto.isPresent()) {
			UserDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<UserDto>(HttpStatus.NO_CONTENT);
		}
    }

    @ResponseBody
	@GetMapping("/REST_EMAIL/{email}")
    public ResponseEntity<UserDto> getUserEmailById(@PathVariable("email") String email) {
    	Optional<UserDto> oDto = service.findByEmail(email);
		if (oDto.isPresent()) {
			UserDto dto = oDto.get();
			return new ResponseEntity<>(dto, HttpStatus.OK);
		} else {
			return new ResponseEntity<UserDto>(HttpStatus.NO_CONTENT);
		}
    }


    @ResponseBody 
	@PutMapping("/REST")
    public ResponseEntity<UserDto> updateUserById(@Valid @NonNull @RequestBody UserDto dto) {
        Optional<UserDto> oDto = service.findById(dto.getId());
        if (oDto.isPresent()) {
        	return new ResponseEntity<>(service.save(dto), HttpStatus.OK);
        } return new ResponseEntity<UserDto>(HttpStatus.NO_CONTENT);
    }


	@ResponseBody 
	@DeleteMapping("/REST/{id}")
    public ResponseEntity<UserDto> deleteUserById(@PathVariable("id") Long id) {
        Optional<UserDto> oDto =  service.findById(id);
        if (oDto.isPresent()) {
        	UserDto dto = oDto.get();
            service.delete(oDto.get());
            return new ResponseEntity<>(dto, HttpStatus.OK);
        } else return new ResponseEntity<UserDto>(HttpStatus.NO_CONTENT);
    }
}