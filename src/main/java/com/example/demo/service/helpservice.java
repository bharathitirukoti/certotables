package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.helpmodels;
import com.example.demo.repository.helprepository;

@Service
public class helpservice {
	@Autowired
	helprepository repo;
	public String add(helpmodels h) {
		repo.save(h);
		return"Sucessfully added";
	}
public List<helpmodels> getall(){
	return repo.findAll();
			}
}
