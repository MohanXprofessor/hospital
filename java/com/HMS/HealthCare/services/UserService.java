package com.HMS.HealthCare.services;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.HMS.HealthCare.dto.UserRequest;
import com.HMS.HealthCare.entity.User;
import com.HMS.HealthCare.enumm.Role;
import com.HMS.HealthCare.enumm.RoleName;
import com.HMS.HealthCare.repository.UserRepository;
import com.HMS.HealthCare.repository.UserRoles;

@Service
public class UserService {
	 @Autowired
	    private UserRepository userRepo;

	    @Autowired
	    private UserRoles roleRepo;

	    @Autowired
	    private PasswordEncoder encoder;

	    public User registerUser(UserRequest userRequest) {
	        if (userRepo.existsByUsername(userRequest.getUsername())) {
	            throw new RuntimeException("Username already exists");
	        }

	        User user = new User();
	        user.setUsername(userRequest.getUsername());
	        user.setPassword(encoder.encode(userRequest.getPassword()));

	        Set<Role> userRoles = new HashSet();
	        for (RoleName roleName : userRequest.getRoles()) {
	            Role role = roleRepo.findByName(roleName)
	                    .orElseThrow(() -> new RuntimeException("Role not found: " + roleName));
	            userRoles.add(role);
	        }

	        user.setRoles(userRoles);
	        return userRepo.save(user);
	    }

	    public Optional<User> findByUsername(String username) {
	        return userRepo.findByUsername(username);
	    }
	}

