package com.HMS.HealthCare.config;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

	  @GetMapping("/mylogin")
	  public String loginPage() {
	      return "mylogin"; // loads mylogin.html
	  }
	  
	  @GetMapping("/dashboard")
	    public String dashboard() {
	        return "dashboard"; // loads templates/dashboard.html
	    }
}
