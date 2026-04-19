package com.twg.springcloud.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.twg.springcloud.entities.Patient;
import com.twg.springcloud.service.PatientService;

@RestController              //Class ni REST API controller ga mark chestundi
@RequestMapping("/patients") //Defines the base URL or endpoint mapping for the controller or method.

public class PatientController {
	
	@Autowired
	private PatientService patientService;
	
	@GetMapping("/{id}")
	public Patient getPatient(@PathVariable("id") int id)
	{
		Patient patient = patientService.findById(id);
		return patient;
	}
	 
	@GetMapping("/")
	public List<Patient> findAllPatients()
	{
		List<Patient> patient = patientService.findAll();
		return patient;
	}
	@PostMapping("/")
	public Patient savePatientDetails(@RequestBody Patient patient) //Converts JSON request body → Java object.
	{
		Patient savedPatient = patientService.savePatient( patient);
		return savedPatient;
		
	
	}
	
	@PutMapping("/")
	public Patient updatePatientDetails(@RequestBody Patient patient) //Converts JSON request body → Java object.
	{
		Patient updatedPatient = patientService.updatePatient( patient);
		return updatedPatient;
		
	
	}
	@DeleteMapping("/{id}")
	public void delete(@PathVariable("id") int id)
	{
		Patient patient = patientService.findById(id);
		patientService.deletePatient(patient);
		
		
		
	}
	

}


/* @RestController 
 RESTful API Controller means a class that handles HTTP requests and returns data (usually JSON) using REST principles.
Simple ga cheppali ante:
Client request pampistundi (GET, POST, PUT, DELETE)
Controller aa request ni handle chestundi
Service ni call chesi data tisukoni JSON ga return chestundi

Telugu lo simple ga:
REST API controller ante client requests ni handle chesi data ni JSON format lo return chese class.
*/
