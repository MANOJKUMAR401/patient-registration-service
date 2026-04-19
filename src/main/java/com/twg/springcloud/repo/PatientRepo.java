package com.twg.springcloud.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.twg.springcloud.entities.Patient;

public interface PatientRepo extends JpaRepository<Patient, Integer> {
	

}

/*
 IMPORTAND:SQL queries rayakunda database operations cheyyadaniki Spring Data JPA help chestundi.
 
 Spring Data JPA automatically creates the implementation for CRUD operations.
 
Methods you automatically get
Without writing any code you get:

save()
findById()
findAll()
delete()
deleteById()

 */
