package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.mobilemodels;
import com.example.demo.service.mobileservice;

@RestController
@RequestMapping("/api/v1")
public class mobilecontroller {
@Autowired
mobileservice service;
@PostMapping("/add4")
public String add(@RequestBody mobilemodels M) {
	return service.add(M);
	
}
@GetMapping("/getall4")
public List<mobilemodels>getall(){
	return service.getall();
}
}
