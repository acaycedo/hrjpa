package com.devsenior.acaycedo.hrjpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.acaycedo.hrjpa.entity.Job;

public interface JobRepository extends JpaRepository<Job, Integer>{
    
}
