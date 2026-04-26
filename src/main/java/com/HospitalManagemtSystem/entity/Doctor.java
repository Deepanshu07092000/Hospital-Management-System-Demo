package com.HospitalManagemtSystem.entity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Doctor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false,length = 50)
	private String name;
	
	@Column(length = 50)
	private String specialization;
	
	@Column(nullable = false,unique = true,length = 100)
	private String email;
	
	
	@ManyToMany(mappedBy = "doctors")
	@Builder.Default
	@JsonIgnore      //--- it stops the json recusion(@JsonManagedReference and @JsonBackReference)
	private Set<Department> departments = new HashSet<>();

	@OneToMany(mappedBy = "doctor")
	@Builder.Default
	@JsonIgnore
	private List<Appointment> appointments = new ArrayList<>();
	

}
