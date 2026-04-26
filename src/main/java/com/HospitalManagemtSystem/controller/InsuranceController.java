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

import com.HospitalManagemtSystem.Service.InsuranceService;
import com.HospitalManagemtSystem.entity.Insurance;


@RestController
public class InsuranceController {
	
	@Autowired
	private InsuranceService insuranceService;
	
	@GetMapping("/insurance")
	public List<Insurance> getAllInsurance(){
		return insuranceService.getAllInsurance();
	}
	
	@GetMapping("/insurance/id/{id}")
	public Insurance getInsuranceById(@PathVariable Long id) {
		return insuranceService.getInsuranceById(id);
	}
	
	@GetMapping("/insurance/{policyNumber}")
	public Insurance getInsuranceBypolicyNumber(@PathVariable String policyNumber) {
		return insuranceService.getInsuranceByPolicyNumber(policyNumber);
	}
	
	@PostMapping("/insurance")
	public Insurance createInsurance(@RequestBody Insurance insurance) {
		return insuranceService.saveInsurance(insurance);
	}
	
	@PutMapping("/insurance/{id}")
	public Insurance updateInsurance(@PathVariable Long id, @RequestBody Insurance insurance) {
		return insuranceService.updateInsurance(id, insurance);
	}
	
	@DeleteMapping("/insurance/{id}")
	public String deleteInsurance(@PathVariable Long id) {
	      insuranceService.deleteInsuranceById(id);
	      return "Insurance deleted successfully......";
	}

}
