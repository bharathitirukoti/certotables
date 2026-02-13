package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Bannermodels;
import com.example.demo.service.Bannerservcie;

@RestController
@RequestMapping("/api/v1")
public class Bannercontroller {
@Autowired
Bannerservcie servcie;
@PostMapping("/take")
public String add(@RequestBody Bannermodels B) {
	return servcie.add(B);
	
}
@GetMapping("/takeall")
public List<Bannermodels> getall(){
	return servcie.getall();
			}
}
