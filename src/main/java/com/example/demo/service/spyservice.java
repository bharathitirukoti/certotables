package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.spymodels;
import com.example.demo.repository.spyrepository;

@Service
public class spyservice {
@Autowired
spyrepository repo;
public String add(spymodels s) {
	repo.save(s);
	return "Sucessfully added";
}
public List<spymodels> getall(){
	return repo.findAll();
}
}
