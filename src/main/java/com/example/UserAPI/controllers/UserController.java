package com.example.UserAPI.controllers;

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
import org.springframework.web.bind.annotation.RestController;

import com.example.UserAPI.dtos.UserDto;
import com.example.UserAPI.entities.UserEntity;
import com.example.UserAPI.services.UserService;

import jakarta.validation.Valid;

@RestController
public class UserController {

	@Autowired
	UserService user;
	
	@PostMapping("/users")
	public ResponseEntity<UserEntity> addUser(@RequestBody @Valid UserDto userDto){
		return ResponseEntity.status(HttpStatus.CREATED).body(user.addUser(userDto));
	}
	
	@GetMapping("/users/{id}")
	public ResponseEntity<Object> findUserById(@PathVariable Long id){
		if(user.findUserById(id).isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found!");
		}
		return ResponseEntity.status(HttpStatus.OK).body(user.findUserById(id));
	}
	
	@GetMapping("/users")
	public ResponseEntity<List<UserEntity>> findAll(){
		return ResponseEntity.status(HttpStatus.OK).body(user.findAll());
	}
	
	@PutMapping("/users/{id}")
	public ResponseEntity<Object> updateUser(@PathVariable Long id, @RequestBody @Valid UserDto userDto){
		Optional<UserEntity> updatedUser = user.updateUser(id, userDto);
		if(updatedUser.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found!");
		}
		return ResponseEntity.status(HttpStatus.OK).body(updatedUser.get());
	}
	
	@DeleteMapping("/users/{id}")
	public ResponseEntity<Object> deleteUser(@PathVariable Long id){
		if(user.findUserById(id).isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not found!");
		}
		user.deleteUser(id);
		return ResponseEntity.status(HttpStatus.OK).body("User deleted!");
	}
}
