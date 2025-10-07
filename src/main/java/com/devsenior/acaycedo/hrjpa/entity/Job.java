package com.devsenior.acaycedo.hrjpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

//La Clase no va en plural
@Data
@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_id")
    private Integer id;

    @Column(name = "job_title", length = 35, nullable = false)
    private String name;

    @Column(name = "min_salary", precision = 8, scale = 2)
    private Double minSalary;

    @Column(name = "max_salary", precision = 8, scale = 2)
    private Double maxSalary;
    
}
