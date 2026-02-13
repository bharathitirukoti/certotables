package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Lovedmodels;
@Repository
public interface Lovedrepository extends JpaRepository<Lovedmodels, Integer>{

}
