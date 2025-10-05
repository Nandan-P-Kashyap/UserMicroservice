package com.user.service;

import java.util.List;

import com.user.dto.NewUserDto;
import com.user.entities.UserEntity;

public interface UserService {
	
	public List<UserEntity> getallUsers() ;
	public UserEntity getById(Long userId);
	
	public UserEntity registerNewUser(NewUserDto newUser);

	public UserEntity updateUser(Long userId, NewUserDto dto);

	public void deleteUser(Long userId);

}
