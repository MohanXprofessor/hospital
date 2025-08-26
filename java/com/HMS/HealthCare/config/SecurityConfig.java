package com.HMS.HealthCare.config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	
@Autowired
	private MyUserDetail myservice;
	
	@Bean
	UserDetailsService userDetailsService()
	{
		return myservice;
	}
		
	@Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
	   
    @Bean
    public AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService,
                                                         PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder);
        return authProvider;
    }
	
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // Disable CSRF for APIs
        http.csrf(csrf -> csrf.disable());

        // Role-based authorization
        http.authorizeHttpRequests(auth -> auth
        		.requestMatchers("/home").permitAll()
                .requestMatchers("/mylogin").permitAll()
                .requestMatchers("/doctors/create").hasRole("ADMIN")
                .requestMatchers("/doctors/**").hasAnyRole("ADMIN","DOCTOR")
                .requestMatchers("/doctors/**").hasRole("DOCTOR")
                
                .requestMatchers("/appointments/**").hasRole("ADMIN")
                
               
               
               
                .anyRequest().authenticated()
        );

        // Form login (browser)
        http.formLogin(form -> form
                .loginPage("/mylogin")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/dashboard", true)
                .permitAll()
        );

        // Basic auth (for Postman)
        http.httpBasic();

        // Logout
        http.logout(logout -> logout.permitAll());

        return http.build();
    }
}