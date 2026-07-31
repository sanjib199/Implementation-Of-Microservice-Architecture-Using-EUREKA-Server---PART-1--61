package com.sanjib.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetRestController {

	@GetMapping("/greet")
	public String greeetMsg() {
		
		return "Hi I am in Bangalore";
		
	}
}
