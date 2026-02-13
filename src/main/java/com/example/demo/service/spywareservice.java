package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.spywaremodels;
import com.example.demo.repository.spywarerepository;

@Service
public class spywareservice {
	@Autowired
	spywarerepository repo;
	public String add(spywaremodels s) {
		repo.save(s);
		return"Sucessfully added";
		
	}
	public List<spywaremodels>getall(){
		return repo.findAll();
	}

}
