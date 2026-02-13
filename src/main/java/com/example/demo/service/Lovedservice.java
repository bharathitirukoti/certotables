package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Lovedmodels;
import com.example.demo.repository.Lovedrepository;

@Service
public class Lovedservice {
@Autowired
Lovedrepository repo;
public String add(Lovedmodels L) {
    repo.save(L);
return "Sucessfully added";
	
}

public List<Lovedmodels> getall(){
	return repo.findAll();
	
}
}
