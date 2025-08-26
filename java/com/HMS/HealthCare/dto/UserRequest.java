package com.HMS.HealthCare.dto;

import java.util.Set;

import com.HMS.HealthCare.enumm.RoleName;

import lombok.Data;

@Data
public class UserRequest {
	//Your DTO (UserRequest) is not an entity, it’s just a helper class to transfer
	// request data (from Angular / Postman → backend).
	private String username;
	
    private String password;
    
    private Set<RoleName> roles;
    
}
