package com.Trimble.cars.mapper;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.Trimble.cars.dto.UserDto;
import com.Trimble.cars.dto.UserDtoHistory;
import com.Trimble.cars.entity.User;
import com.Trimble.cars.entity.User.Role;
@Component
public class UserMapper {
	
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
	
	public User  userdtoToUsr(UserDto userdto,Role role) {
		
		User user=new User();
		
		user.setUsername(userdto.getUsername());
		user.setPassword(passwordEncoder.encode(userdto.getPassword()));
		user.setRoles(Set.of(role));   	 
		
		return user;
	}
	
public UserDto  userToUserDto(User user,Role role) {
		
	UserDto userdto=new UserDto();
		
		userdto.setUsername(user.getUsername());
		userdto.setPassword(user.getPassword());
		userdto.setRoles(Set.of(role));   
		
		return userdto;
	}

public UserDtoHistory  toUserDto(User user) {
	
	UserDtoHistory userdto=new UserDtoHistory();
		
		userdto.setUsername(user.getUsername());
		//userdto.setId(user.getId());
		   
		
		return userdto;
	}

}
