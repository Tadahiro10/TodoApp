package com.example.demo.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MyApiController {
	@GetMapping("/front")
	public Map<String, String> front(){
		return Map.of("message", "SpringBootからの応答です");
	}
}
