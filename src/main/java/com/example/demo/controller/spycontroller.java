package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.spymodels;
import com.example.demo.service.spyservice;

@RestController
@RequestMapping("/api/v1")
public class spycontroller {
	@Autowired
	spyservice service;
	@PostMapping("/add7")
	public String add(@RequestBody spymodels y) {
		return service.add(y);
	}
	
@GetMapping("/getall7")
public List<spymodels>getall(){
	return service.getall();
}
}
