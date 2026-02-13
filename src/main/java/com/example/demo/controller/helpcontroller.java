package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.helpmodels;
import com.example.demo.service.helpservice;

@RestController
@RequestMapping("/api/v1")
public class helpcontroller {
@Autowired
helpservice service;
@PostMapping("/add6")
public String add(@RequestBody helpmodels h) {
return service.add(h);
}
@GetMapping("/getall6")
public List<helpmodels>getall(){
	return service.getall();
}
}
