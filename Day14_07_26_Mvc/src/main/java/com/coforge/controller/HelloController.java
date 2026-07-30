package com.coforge.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
public class HelloController {
	@RequestMapping("/hello")
	public String sayHello() {
		return "Hello World!";
	}
	
	@RequestMapping("/name")
	public String printName() {
		return "My name is Shivansh";
	}
	
	@RequestMapping("/welcome")
	public String welcome() {
		return "Welcome";
	}
}
