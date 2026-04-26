package com.HospitalManagemtSystem.Service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HospitalManagemtSystem.Repository.PatientRepository;
import com.HospitalManagemtSystem.entity.Patient;
import com.HospitalManagemtSystem.entity.Insurance;
import com.HospitalManagemtSystem.Repository.InsuranceRepository;

@Service
public class PatientService {
	
	@Autowired
	private PatientRepository patientRepository;
	
	@Autowired
	private InsuranceRepository insuranceRepository;
	
	//------- Save the patient details-----------------------//
	public Patient savePatient(Patient patient) {

	    //---------- Check if insurance is coming from request
	    if (patient.getInsurance() != null && patient.getInsurance().getId() != null) {

	        //------ Fetch REAL insurance from DB
	        Insurance insurance = insuranceRepository.findById(patient.getInsurance().getId()).orElseThrow(() -> new RuntimeException("Insurance not found"));

	        //------ Set managed entity
	        patient.setInsurance(insurance);
	    }

	    //------ Save patient
	    return patientRepository.save(patient);
	}
	
	//------ Get all the Patients----------------------------//
	public List<Patient> getAllPatients(){
		return patientRepository.findAll();
	}
	
	//---------Get patient by id--------------------------------//
	public Patient getPatientById(Long id) {
		return patientRepository.findById(id).orElseThrow(() -> new RuntimeException("Patient not found"));
	}
	
	//---------- Delete patient by id-------------------------------//
	public void deletePatientById(Long id) {
		patientRepository.deleteById(id);
	}
	
	//------------ Update patient by id---------------------------------//
	public Patient updatePatient(Long id, Patient updatedPatient) {
		Patient existingPatient = patientRepository.findById(id).orElseThrow(()-> new RuntimeException("Patient not found with the given id"));
		
		existingPatient.setName(updatedPatient.getName());
		existingPatient.setEmail(updatedPatient.getEmail());
		existingPatient.setGender(updatedPatient.getGender());
		existingPatient.setBirthDate(updatedPatient.getBirthDate());
		existingPatient.setBloodGroup(updatedPatient.getBloodGroup());
		
		
		 //--------Handle Insurance
	    if (updatedPatient.getInsurance() != null) {

	        //--------------- If ID is present → link existing insurance
	        if (updatedPatient.getInsurance().getId() != null) {

	            Insurance insurance = insuranceRepository.findById(updatedPatient.getInsurance().getId())
	                    								 .orElseThrow(() -> new RuntimeException("Insurance not found"));

	            existingPatient.setInsurance(insurance);
	        } 
	        else {
	            //----------------- New insurance object → create new
	            existingPatient.setInsurance(updatedPatient.getInsurance());
	        }

	    } else {
	        //---------------------- Remove insurance (no delete now)
	        existingPatient.setInsurance(null);
	    }
		return patientRepository.save(existingPatient);
		
	}
}
