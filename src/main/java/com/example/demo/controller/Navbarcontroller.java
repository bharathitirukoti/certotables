package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Navbar;
import com.example.demo.service.Navbarservice;
@RestController
@RequestMapping("/api/v1")
public class Navbarcontroller {
@Autowired
Navbarservice service;
@PostMapping("/add")

public String adddata(@RequestBody Navbar n) {
	return service.adddata(n);
}
@GetMapping("/getall")
public List<Navbar> getall(){
	return service.getall();
}

}
