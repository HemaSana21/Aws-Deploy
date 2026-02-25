package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class cseController {
	@GetMapping("/home")
	public String disk() {
		return "Welcome to Jenkins AWS";
	}
	@GetMapping("/cse")
	public String disk1() {
		return "Welcome to Aditya University";
	}
}
