package com.HospitalManagemtSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HospitalManagemtSystem.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {

}
