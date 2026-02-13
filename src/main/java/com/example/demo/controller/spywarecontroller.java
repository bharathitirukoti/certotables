package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.spywaremodels;
import com.example.demo.service.spywareservice;

@RestController
@RequestMapping("/api/v1")
public class spywarecontroller {
	@Autowired
	spywareservice service;
	@PostMapping("/add5")
	public String add(@RequestBody spywaremodels s) {
		return service.add(s);
	}
@GetMapping("/getall5")
public List<spywaremodels>getall(){
	return service.getall();
}
}
