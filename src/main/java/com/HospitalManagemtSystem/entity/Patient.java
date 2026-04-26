package com.HospitalManagemtSystem.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.HospitalManagemtSystem.entity.type.BloodGroupType;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
//import lombok.ToString;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "patient")
public class Patient {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false , length = 50)
	private String name;
	
//	@ToString.exclude             // do not print(hide this field when object is created)//
	private LocalDate birthDate;
	
	@Column(unique = true, nullable = false, length = 50)
	private String email;
	
	
	private String gender;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDate createdAt;
	
	@Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;
	
	@OneToOne(cascade = CascadeType.MERGE, fetch = FetchType.LAZY)
	@JoinColumn(name = "patient_insurance_id")  //owning side
	private Insurance insurance;
	
	@Builder.Default
//	@ToString.Exclude
	@OneToMany(mappedBy = "patient")
	@JsonIgnore
	private List<Appointment> appointments = new ArrayList<>();
}
