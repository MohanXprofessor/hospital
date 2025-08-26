package com.HMS.HealthCare.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.HMS.HealthCare.dto.UserRequest;
import com.HMS.HealthCare.entity.User;

import com.HMS.HealthCare.services.UserService;


@RestController
@RequestMapping("/api/cusers")
public class UserController {
	
	 @Autowired
	    private UserService userService;

	    @PostMapping("/register")
	    public ResponseEntity<User> registerUser(@RequestBody UserRequest userRequest) {
	        return ResponseEntity.ok(userService.registerUser(userRequest));
	    }

	    @GetMapping("/{username}")
	    public ResponseEntity<Optional<User>> getUser(@PathVariable String username) {
	        return ResponseEntity.ok(userService.findByUsername(username));
	    }
	    
}


