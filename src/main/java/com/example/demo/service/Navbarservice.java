package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Navbar;
import com.example.demo.repository.Navbarrepository;
@Service
public class Navbarservice {
@Autowired
Navbarrepository repo;
public String adddata(Navbar n) {
	repo.save(n);
	return "Succesfully added";
}
public List<Navbar> getall(){
	return repo.findAll();
}



}
