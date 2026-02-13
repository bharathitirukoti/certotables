package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Lovedmodels;
import com.example.demo.service.Lovedservice;
@RestController
@RequestMapping("/api/v1")
public class Lovedcontroller {
@Autowired
Lovedservice service;
@PostMapping("add3")
public String add(@RequestBody Lovedmodels L) {
	return service.add(L);
}
@GetMapping("/getall3")
public List<Lovedmodels>getall(){
	return service.getall();
}


	

}
