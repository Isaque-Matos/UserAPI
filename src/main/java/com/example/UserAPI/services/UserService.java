package com.example.UserAPI.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.UserAPI.dtos.UserDto;
import com.example.UserAPI.entities.UserEntity;
import com.example.UserAPI.repositories.UserRepository;

@Service
public class UserService {

	@Autowired
	UserRepository userRepo;
	
	public UserEntity addUser(UserDto userDto){
		var user = new UserEntity();
		BeanUtils.copyProperties(userDto, user);
		return userRepo.save(user);
	}
	
	public Optional<UserEntity> findUserById(Long id){
		Optional<UserEntity> userO = userRepo.findById(id);
		if(userO.isEmpty()) {
			return Optional.empty();
		}
		return userO;
	}
	
	public List<UserEntity> findAll(){
		List<UserEntity> userO = userRepo.findAll();
		return userO;
	}
	
	public void deleteUser(Long id){
		userRepo.deleteById(id);
	}
	
	public Optional<UserEntity> updateUser(Long id, UserDto userDto){
		Optional<UserEntity> userO = userRepo.findById(id);
		var userEntity = new UserEntity();
		if(userO.isEmpty()) {
			return Optional.empty();
		}
		userEntity = userO.get();
		BeanUtils.copyProperties(userDto, userEntity);
		userRepo.save(userEntity);
		return Optional.of(userEntity);
		
	}
}
