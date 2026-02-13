package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.latestmodels;
import com.example.demo.repository.latestrepository;

@Service
public class latestservice {
@Autowired
latestrepository repo;
public String add(latestmodels l) {
	repo.save(l);
	return "Successfully added";

}
public List<latestmodels>getall(){
	return repo.findAll();
}
}
