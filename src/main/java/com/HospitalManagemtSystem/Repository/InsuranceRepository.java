package com.HospitalManagemtSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HospitalManagemtSystem.entity.Insurance;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
	
	
	//----------- Custom method-------------------------------------//
	Insurance findByPolicyNumber(String PolicyNumber);

}
