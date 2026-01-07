package edu.cjc.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import edu.cjc.app.model.Login;
import edu.cjc.app.repository.LoginRepository;

@RestController
public class LoginController {
	

	 @Autowired
	    private LoginRepository repo;

	    @PostMapping("login")
	    public String login(@RequestBody Login login) {

	        Login user = repo.findByUsernameAndPassword(
	                login.getUsername(),
	                login.getPassword());

	        if (user != null) {
	            return "Login Success";
	        } else {
	            return "Invalid Credentials";
	        }
	    }
	}
