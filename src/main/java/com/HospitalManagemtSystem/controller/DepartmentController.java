package com.HospitalManagemtSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.HospitalManagemtSystem.Service.DepartmentService;
import com.HospitalManagemtSystem.entity.Department;

@RestController
public class DepartmentController {
	
	@Autowired 
	private DepartmentService departmentService;
	
	//----------------- Create the new department----------------------------------------------------
	@PostMapping("/department")
	public Department createDepartment(@RequestBody Department department) {
		return departmentService.saveDepartment(department);
	}
	
	 //-------------------------GET all departments--------------------------------------------------
    @GetMapping("/departments")
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }
    
    //----------------- Get the department with the id(return list of doctors)-----------------------
    @GetMapping("/departments/{id}")
    public Department getDepartmentById(@PathVariable Long id){
    	return departmentService.getDepartmentById(id);
    }
    
    //------------------ Update the department(change headDoctor)------------------------------------
    /*
     * url -> PUT /departments/1?headDoctorId=5 (update only the headDoctor)
     * url -> PUT /departments/1?doctorId=6 (update only the doctor)
     * url -> PUT /departments/1?headDoctorId=5&doctorId=6 (update headDoctor and doctor)
     */
    @PutMapping("/departments/{id}")							
    public Department updateDepartment(							
            @PathVariable Long id,
            @RequestParam(required = false) Long headDoctorId,
            @RequestParam(required = false) Long doctorId) {

        return departmentService.updateDepartment(id, headDoctorId, doctorId);
    }
    
    //--------------------- Delete the department(delete headDoctor or particular doctor from the department)----
    /*
     * url -> DELETE /departments/1?headDoctorId=5 (delete the headDoctor)
     * url -> DELETE /departments/1?doctorId=6 (delete  the doctor)
     * url -> DELETE /departments/1?headDoctorId=5&doctorId=6 (delete headDoctor and doctor)
     */
    @DeleteMapping("/departments/{id}")
    public Department deleteDepartment(
            @PathVariable Long id,
            @RequestParam(required = false) Long headDoctorId,
            @RequestParam(required = false) Long doctorId) {

        return departmentService.deleteDepartment(id, headDoctorId, doctorId);
    }
    
    
}
