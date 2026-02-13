package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.latestmodels;
import com.example.demo.service.latestservice;

@RestController
@RequestMapping("/api/v1")
public class latestcontroller {
	@Autowired
	latestservice service;
	@PostMapping("/add8")
	public String add(@RequestBody latestmodels l) {
		return service.add(l);
	}
@GetMapping("/getall8")
public List<latestmodels>getall(){
	return service.getall();
}
}
