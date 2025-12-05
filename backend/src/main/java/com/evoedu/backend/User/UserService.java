package com.evoedu.backend.User;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

@Service
@Transactional
public class UserService {

    @Autowired
    UserRepository data;

    public List<UserDto> findAll(String key){
        if(key != null) {
			List<User> listE = (List<User>) data.findAll(key);
			List<UserDto> listDto = new ArrayList<>();
			for (User e : listE) {
				listDto.add(e.toDto());
			}
			return listDto;		
		}
		List<User> listE = (List<User>) data.findAll();
		List<UserDto> listDto = new ArrayList<>();
		for (User e : listE) {
			listDto.add(e.toDto());
		}
		return listDto;	
    }

    public Optional<UserDto> findById(Long id){
        Optional<User> oe = data.findById(id);
        User e = oe.get();
        UserDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }

    public Optional<UserDto> findByEmail(String email){
        Optional<User> oe = data.findByEmail(email);
        User e = oe.get();
        UserDto dto = e.toDto();
        return Optional.ofNullable(dto);
    }


    public UserDto save(UserDto dto){
        User e =  data.save(dto.toEntity());
        return e.toDto();
    }


    public void delete(UserDto dto){
        data.delete(dto.toEntity());
    }
}