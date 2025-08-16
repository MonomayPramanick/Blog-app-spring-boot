package com.blog.boot.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blog.boot.model.User;
import com.blog.boot.payloads.UserDto;


public interface UserService {

	UserDto registerNewUser(UserDto user);
	UserDto createUser(UserDto user);
	
	UserDto updateUser(UserDto user,Integer userId);
	UserDto getUserById(Integer userId);
	List<UserDto> getAllUsers();
	void deleteUser(Integer userId);
}
