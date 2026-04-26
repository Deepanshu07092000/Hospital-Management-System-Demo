package com.HospitalManagemtSystem.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HospitalManagemtSystem.Repository.DoctorRepository;
import com.HospitalManagemtSystem.entity.Doctor;



@Service
public class DoctorService {
	
	@Autowired
	private DoctorRepository doctorRepository;
	
	//------- Save the doctor details-----------------------//
		public Doctor saveDoctor(Doctor doctor) {
			return doctorRepository.save(doctor);
		}
		
	//------ Get all the Doctors----------------------------//
		public List<Doctor> getAllDoctors(){
			return doctorRepository.findAll();
		}
	
	//---------Get doctor by id--------------------------------//
		public Doctor getDoctorById(Long id) {
			return doctorRepository.findById(id).orElseThrow(() -> new RuntimeException("Doctor not found"));
		}	
		
	//---------- Delete doctor by id-------------------------------//
		public void deleteDoctorById(Long id) {
			doctorRepository.deleteById(id);
		}
		
	//----------- Update doctor by id--------------------------------//
		public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
			Doctor existingDoctor = doctorRepository.findById(id).orElseThrow(() -> new RuntimeException("Doctor not found......"));
			existingDoctor.setName(updatedDoctor.getName());
			existingDoctor.setEmail(updatedDoctor.getEmail());
			existingDoctor.setSpecialization(updatedDoctor.getSpecialization());
			return doctorRepository.save(existingDoctor);
			
		}

}
