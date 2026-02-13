package com.example.demo.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.Bannermodels;
@Repository
public interface Bannerrepository extends JpaRepository<Bannermodels, Integer> {

}
