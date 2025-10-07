package com.devsenior.acaycedo.hrjpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.acaycedo.hrjpa.entity.Country;

public interface CountryRepository extends JpaRepository<Country, String> {
    
}
