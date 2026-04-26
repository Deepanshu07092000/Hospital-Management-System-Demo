package com.HospitalManagemtSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HospitalManagemtSystem.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient,Long> {

}
