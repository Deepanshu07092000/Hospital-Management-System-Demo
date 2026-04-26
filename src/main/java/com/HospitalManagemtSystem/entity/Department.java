package com.HospitalManagemtSystem.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Department {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false,unique = true,length = 100)
	private String name;
	
	@OneToOne
	private Doctor headDoctor;
	
	@ManyToMany							// Hibernate will create the new table("my_dept_doctors") with column name(dept_id,doctor_id)
	@JoinTable(								// inverseJoinColumns will store the foreign key of other table
		        name = "my_dpt_doctors",		// also it uses only in the ManyToMany relation
		        joinColumns = @JoinColumn(name = "dpt_id"),
		        inverseJoinColumns = @JoinColumn(name = "doctor_id")
		    )
	private Set<Doctor> doctors = new HashSet<>();

}
