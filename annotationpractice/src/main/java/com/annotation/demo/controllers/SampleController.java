package com.annotation.demo.controllers;

import org.springframework.validation.DataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.annotation.demo.entities.User;
import com.annotation.demo.propertyeditor.FirstNamePropertyEditor;

@RestController
@RequestMapping("/api/")
public class SampleController {
	
	
	 @InitBinder
	 protected void initBinder(DataBinder binder) {
		 
		 binder.registerCustomEditor(String.class, "firstname", new FirstNamePropertyEditor());
		 
	 }
	 
	@GetMapping("/fetchUser")
	public String fetchUser(@RequestParam(value="firstname") String firstname,
			                @RequestParam(name="lastname") String lastname,
			                @RequestParam(value="age")int age) 
	{
		return ("Fetching the user from api "+firstname+ " and the lastname " +lastname+" and age is "+age);
		
	}
	
	//Path Variable Example
	@GetMapping("/getUser/{firstname}")
	public String getPathVariable(@PathVariable(value="firstname") String firstname ) {
		
		return "fetching and returing data First Name : "+firstname;
		
	}
	
	@PostMapping("/saveUser")
	public String saveUser(@RequestBody User user)
	{
		return "User created "+user.getEmail()+" user email "+user.getEmail(); 
	}

}
