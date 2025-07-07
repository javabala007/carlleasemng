package com.Trimble.cars.service;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.Trimble.cars.dto.CarDto;
import com.Trimble.cars.dto.UserDto;
import com.Trimble.cars.entity.User;
import com.Trimble.cars.entity.User.Role;
import com.Trimble.cars.repository.UserRepository;

@Service
public class UserService {
     @Autowired
	 public UserRepository userrepo;
     @Autowired
     private BCryptPasswordEncoder passwordEncoder;
     
     public User registerOwner(User user) {
    	 
    	  if (userrepo.existsByUsername(user.getUsername())) {
              throw new RuntimeException("Already Registered Owner");
          }
//    	 User usernew=new User();
//    	 usernew.setUsername(user.getUsername());
//    	 usernew.setPassword(passwordEncoder.encode(user.getPassword()));
//    	 usernew.setRoles(Set.of(role));   	 
    	 return userrepo.save(user);
     }
     
     public User registerUser(User user) {
    	 
   	  if (userrepo.existsByUsername(user.getUsername())) {
             throw new RuntimeException("Already Registered Owner");
         }
//   	 User usernew=new User();
//   	 usernew.setUsername(user.getUsername());
//   	 usernew.setPassword(passwordEncoder.encode(user.getPassword()));
//   	 usernew.setRoles(Set.of(role));   	 
   	 return userrepo.save(user);
    }
     
    
}
