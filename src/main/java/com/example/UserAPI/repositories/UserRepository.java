package com.example.UserAPI.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.UserAPI.entities.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long>  {

}
