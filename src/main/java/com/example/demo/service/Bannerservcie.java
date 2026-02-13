package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.Bannermodels;
import com.example.demo.repository.Bannerrepository;

@Service
public class Bannerservcie {
@Autowired
Bannerrepository repo;
public String add(Bannermodels B) {
	repo.save(B);
return "Sucessfully added";

}
public List<Bannermodels> getall(){
	return repo.findAll();
}

}

