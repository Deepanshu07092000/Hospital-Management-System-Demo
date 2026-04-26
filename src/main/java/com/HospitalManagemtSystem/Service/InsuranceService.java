package com.HospitalManagemtSystem.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HospitalManagemtSystem.Repository.InsuranceRepository;
import com.HospitalManagemtSystem.entity.Insurance;

@Service
public class InsuranceService {
	
	@Autowired
	private InsuranceRepository insuranceRepository;
	
	
	//-----------Create(Save) the insurance details----------------------------------------------//
	public Insurance saveInsurance(Insurance insurance) {
		return insuranceRepository.save(insurance);
	}
	
	//----------- Get all insurance details(Read all)--------------------------------------------//
	public List<Insurance> getAllInsurance() {
		return insuranceRepository.findAll();
	}
	
	//-----------Get insurance by id-------------------------------------------------------------//
	public Insurance getInsuranceById(Long id) {
		return insuranceRepository.findById(id).orElseThrow(()-> new RuntimeException("Insurance not found.."));	
	}
	
	//----------- Get insurance by policyNumber---------------------------------------------------//
	public Insurance getInsuranceByPolicyNumber(String policyNumber) {
		return insuranceRepository.findByPolicyNumber(policyNumber);
	}
	//---------- Delete insurance by id----------------------------------------------------------//
	public void deleteInsuranceById(Long id) {
		 insuranceRepository.deleteById(id);
	}
	
	//---------- Update insurance by id-----------------------------------------------------------//
	public Insurance updateInsurance(Long id,Insurance updatedInsurance) {
		Insurance existingInsurance = insuranceRepository.findById(id).orElseThrow(()-> new RuntimeException("Insurance not found.."));
		
		existingInsurance.setPolicyNumber(updatedInsurance.getPolicyNumber());
		existingInsurance.setProvider(updatedInsurance.getProvider());
		existingInsurance.setValidUntil(updatedInsurance.getValidUntil());

	    return insuranceRepository.save(existingInsurance);
	}
	
}
