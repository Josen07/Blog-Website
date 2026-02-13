package com.blogapp.services;

import java.util.List;

import com.blogapp.dto.UserDto;

public interface UserService {

	UserDto createUser(UserDto user);
	UserDto updateUser(UserDto user, Long id);
	UserDto getUserById(Long id);
	List<UserDto> getAllUsers();
	void deleteUser(Long id);
}
