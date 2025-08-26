package com.HMS.HealthCare.config;

import java.util.Optional;
import org.springframework.security.core.userdetails.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.HMS.HealthCare.repository.UserRepository;

@Service
public class MyUserDetail implements UserDetailsService {

	@Autowired
	private UserRepository userRepo;
	
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Optional<com.HMS.HealthCare.entity.User> user= userRepo.findByUsername(username);
		
		if(user.isPresent())
		{
			var userobj=user.get();
			return User.builder()				
					.username(userobj.getUsername())
					.password(userobj.getPassword())
					.roles(
						    userobj.getRoles()
						        .stream()
						        .map(role -> role.getName().name()) // ADMIN, DOCTOR etc.
						        .toArray(String[]::new)
						)
					.build();
		}else
		{
			throw new UsernameNotFoundException(username);
		}
		
	}

}
