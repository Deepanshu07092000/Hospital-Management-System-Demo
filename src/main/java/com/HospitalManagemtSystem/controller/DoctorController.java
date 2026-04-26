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

import com.HospitalManagemtSystem.Service.DoctorService;
import com.HospitalManagemtSystem.entity.Doctor;



@RestController
public class DoctorController {
	
	@Autowired
	private DoctorService doctorService;
	
	@GetMapping("/doctor")
	public List<Doctor> getAllDoctor(){
		return doctorService.getAllDoctors();
	}
	
	@GetMapping("/doctor/{id}")
	public Doctor getDoctorById(@PathVariable Long id) {
		return doctorService.getDoctorById(id);
	}
	
	@PostMapping("/doctor")
	public Doctor createDoctor(@RequestBody Doctor doctor) {
		return doctorService.saveDoctor(doctor);
	}
	
	@PutMapping("/doctor/{id}")
	public Doctor updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor) {
		return doctorService.updateDoctor(id, doctor);
		
	}
	
	@DeleteMapping("/doctor/{id}")
	public String deleteDoctor(@PathVariable Long id) {
		 doctorService.deleteDoctorById(id);
		 return "Doctor deleted Successfully......";
	}
	

}
