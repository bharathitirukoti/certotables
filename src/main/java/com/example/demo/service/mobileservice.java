package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.mobilemodels;
import com.example.demo.repository.mobilerepository;



@Service
public class mobileservice {
@Autowired
mobilerepository repo;
public String add(mobilemodels M) {
	repo.save(M);
return "sucessfully added";
	
}
public List<mobilemodels> getall(){
	return repo.findAll();
	
}

}
