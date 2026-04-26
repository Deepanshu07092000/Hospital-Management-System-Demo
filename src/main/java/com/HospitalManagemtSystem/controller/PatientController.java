package com.HospitalManagemtSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.HospitalManagemtSystem.Service.PatientService;
import com.HospitalManagemtSystem.entity.Patient;

@RestController
public class PatientController {
	
	@Autowired
	private PatientService patientService;
	
	
	@GetMapping("/patients")
	public List<Patient> getAllPatient(){
		return patientService.getAllPatients();
	}
	
	@GetMapping("/patients/{id}")
	public Patient getPatientById(@PathVariable Long id) {
		return patientService.getPatientById(id);
	}
	
	
	@PostMapping("/patients")
	public Patient createPatient(@RequestBody Patient patient) {
		return patientService.savePatient(patient);
	}
	
	@PutMapping("/patients/{id}")
	public Patient updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
		return patientService.updatePatient(id, patient);
		
	}
	
	@DeleteMapping("/patients/{id}")
	public String deletePatient(@PathVariable Long id) {
		 patientService.deletePatientById(id);
		 return "Patient deleted Successfully......";
	}
	

}
