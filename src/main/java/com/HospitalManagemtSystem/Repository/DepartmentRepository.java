package com.HospitalManagemtSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HospitalManagemtSystem.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department,Long> {

}
