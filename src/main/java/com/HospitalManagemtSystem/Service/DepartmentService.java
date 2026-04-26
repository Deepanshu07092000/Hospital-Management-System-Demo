package com.HospitalManagemtSystem.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HospitalManagemtSystem.Repository.DepartmentRepository;
import com.HospitalManagemtSystem.Repository.DoctorRepository;
import com.HospitalManagemtSystem.entity.Department;
import com.HospitalManagemtSystem.entity.Doctor;

@Service
public class DepartmentService {
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	@Autowired
	private DoctorRepository doctorRepository;
	
	//--------------- Create the department (checking the headDoctor and returning the doctor list)-----------------//
	 public Department saveDepartment(Department dept) {
		 
		//--------- Step 1: Validate headDoctor (MANDATORY)
		    if (dept.getHeadDoctor() == null || dept.getHeadDoctor().getId() == null) {
		        throw new RuntimeException("Head Doctor is required to create Department");
		    }

		    //------ Step 2: Fetch Head Doctor
		    Long headId = dept.getHeadDoctor().getId();

		    Doctor headDoctor = doctorRepository.findById(headId).orElseThrow(() -> new RuntimeException("Head Doctor not found"));

		    dept.setHeadDoctor(headDoctor);

		    //------- Step 3: Handle Doctors (ManyToMany)
		    if (dept.getDoctors() != null && !dept.getDoctors().isEmpty()) {

		        Set<Doctor> doctorsSet = new HashSet<>();

		        for (Doctor d : dept.getDoctors()) {

		            if (d.getId() == null) {
		                throw new RuntimeException("Doctor ID cannot be null");
		            }

		            Doctor doctor = doctorRepository.findById(d.getId()).orElseThrow(() -> new RuntimeException("Doctor not found with id: " + d.getId()));

		            doctorsSet.add(doctor);
		        }

		        dept.setDoctors(doctorsSet);
		    }

		    return departmentRepository.save(dept);
	    }
	 
	 //--------------Get all the department--------------------------------------------------------//
	 public List<Department> getAllDepartments() {
	        return departmentRepository.findAll();
	    }
	 
	 //------------- Get the department by id-------------------------------------------------------//
	 public Department getDepartmentById(Long id) {
			return departmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Department not found......."));
		}
	 
	 //------------- Update the department(change the headDoctor or adding a new doctor to department)--------------//
	 public Department updateDepartment(Long deptId, Long headDoctorId, Long doctorId) {

		    //------------- Step 1: Fetch Department
		    Department department = departmentRepository.findById(deptId).orElseThrow(() -> new RuntimeException("Department not found...."));

		    //-------------- Step 2: Update Head Doctor (if provided)
		    if (headDoctorId != null) {

		        Doctor headDoctor = doctorRepository.findById(headDoctorId).orElseThrow(() -> new RuntimeException("headDoctor not found...."));

		        department.setHeadDoctor(headDoctor);
		    }

		    //-----------------Step 3: Add Doctor to Department
		    if (doctorId != null) {

		        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(() -> new RuntimeException("Doctor not found......."));

		        //-----------Check if already exists
		        if (department.getDoctors().contains(doctor)) {
		            throw new RuntimeException("Doctor already exists in department");
		        }

		        //------------- Add doctor
		        department.getDoctors().add(doctor);
		    }

		    //------------------ Step 4: Save
		    return departmentRepository.save(department);
		}
	
	//--------------- Delete in department(delete the headDoctor or particular doctor from the department)------------------//
	 public Department deleteDepartment(Long deptId,Long headDoctorId,Long doctorId) {
		 
		 //------------- Step 1: Fetch Department
		    Department department = departmentRepository.findById(deptId).orElseThrow(() -> new RuntimeException("Department not found...."));
		    
		    //---------- Step 2: Remove Head Doctor
		    if (headDoctorId != null) {
		    	
		    		//-----Check if headDoctor is null or not
		        if (department.getHeadDoctor() == null) {
		            throw new RuntimeException("No head doctor assigned to this department....");
		        }
		            
		        	//-------- if headDoctor id does not matches with entered headDoctor id
		        if (!department.getHeadDoctor().getId().equals(headDoctorId)) {
		            throw new RuntimeException("Head doctor ID does not match");
		        }

		        //--------- Remove head doctor
		        department.setHeadDoctor(null);
		    }
		    
		 //------ Step 3: Remove Doctor from List
		    if (doctorId != null) {

		        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(() -> new RuntimeException("Department does not have the doctor....."));

		        //------- Check if doctor exists in department
		        if (!department.getDoctors().contains(doctor)) {
		            throw new RuntimeException("Doctor not part of this department...");
		        }

		        //-------- Remove doctor
		        department.getDoctors().remove(doctor);
		    }

		    //------ Step 4: Save
		    return departmentRepository.save(department);
	 }
	 

}
