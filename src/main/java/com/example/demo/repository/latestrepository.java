package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.latestmodels;
@Repository
public interface latestrepository extends JpaRepository<latestmodels, Integer> {

}
