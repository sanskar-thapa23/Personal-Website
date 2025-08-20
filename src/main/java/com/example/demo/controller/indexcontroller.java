package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class indexcontroller {
@GetMapping("/")
private String index() {
	return "index";
}
@GetMapping("/terms")
private String termsadservices() {
	return "termsandservices";
}
}
