package com.HMS.HealthCare.TestClass;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {
	
	
	 @GetMapping("/hello")
	    public String hello() {
	        return "Hello, authenticated user!";
	    }
	 @GetMapping("/home")
	    public String home() {
	        return "Hello, authenticated user!";
	    }

	    @GetMapping("/admin")
	    public String admin() {
	        return "Hello Admin!";
	    }

	    @GetMapping("/doctor")
	    public String doctor() {
	        return "Hello Doctor!";
	    }
}
