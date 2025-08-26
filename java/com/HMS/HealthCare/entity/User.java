package com.HMS.HealthCare.entity;

import java.util.Set;

import com.HMS.HealthCare.enumm.Role;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Entity
@Data
public class User {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
		
	    @Column(unique = true, nullable = false)
	    private String username;
	    
	    @Column(nullable = false)
	    private String password;
	    
	    // Many users can have many roles
	    @ManyToMany(fetch = FetchType.EAGER)
	    @JoinTable(
	        name = "user_roles" )
	    private Set<Role> roles;
	    
	    private boolean enabled = true;

		

}
