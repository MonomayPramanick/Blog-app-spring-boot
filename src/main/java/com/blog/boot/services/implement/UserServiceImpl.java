package com.blog.boot.services.implement;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.blog.boot.config.AppConstants;
import com.blog.boot.exceptions.*;
import com.blog.boot.model.Role;
import com.blog.boot.model.User;
import com.blog.boot.payloads.UserDto;
import com.blog.boot.repositories.RoleRepo;
import com.blog.boot.repositories.UserRepo;
import com.blog.boot.services.UserService;



@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	private RoleRepo rolerepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
	public UserDto createUser(UserDto userdto) {
		User user=this.Dto_To_User(userdto);
		User saveduser=this.userRepo.save(user);
		return this.UserToDto(saveduser);
	}

	@Override
	public UserDto updateUser(UserDto userDto, Integer userId) {
		User user=this.userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("User"," UserId ",userId));
		
		user.setName(userDto.getName());

		user.setEmail(userDto.getEmail());
		user.setAbout(userDto.getAbout());
		user.setPassword(userDto.getPassword());
		User saveuser=this.userRepo.save(user);
		return UserToDto(saveuser);
	}

	@Override
	public UserDto getUserById(Integer userId) {
		User user=this.userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("User"," UserId ",userId));
		return UserToDto(user);
	}

	@Override
	public List<UserDto> getAllUsers() {
		List<User>users=this.userRepo.findAll();
		List<UserDto>userDtos=users.stream().map(user->this.UserToDto(user)).collect(Collectors.toList());
		return userDtos;
	}

	@Override
	public void deleteUser(Integer userId) {
		User user=userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("User"," UserId ",userId));
		this.userRepo.delete(user);

	}
	
	public User Dto_To_User(UserDto userDto) {
//		User user=new User();
//		user.setId(userDto.getId());
//		user.setName(userDto.getName());
//		user.setEmail(userDto.getEmail());
//		user.setAbout(userDto.getAbout());
//		user.setPassword(userDto.getPassword());
		
		User user=this.modelMapper.map(userDto,User.class);
		return user;
		
	}
	
	public UserDto UserToDto(User user) {
//		UserDto userdto=new UserDto();
//		userdto.setId(user.getId());
//		userdto.setName(user.getName());
//		userdto.setEmail(user.getEmail());
//		userdto.setAbout(user.getAbout());
//		userdto.setPassword(user.getPassword());
		UserDto userdto=this.modelMapper.map(user, UserDto.class);
		
		return userdto;
		
	}

	@Override
	public UserDto registerNewUser(UserDto userDto) {
		User user=this.modelMapper.map(userDto, User.class);
		user.setPassword(this.passwordEncoder.encode(user.getPassword()));
		Role role=this.rolerepo.findById(AppConstants.NORMAL_USER).get();
		user.getRoles().add(role);
		User newuser=this.userRepo.save(user);
		return this.modelMapper.map(newuser, UserDto.class);
	
	}

}
