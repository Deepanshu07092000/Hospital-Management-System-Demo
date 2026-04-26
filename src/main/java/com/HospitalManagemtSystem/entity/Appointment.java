package com.HospitalManagemtSystem.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"patient", "doctor"})
@Builder
public class Appointment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private LocalDateTime appointmentTime;
	
	@Column(length = 500)
	private String reason;
	
	@ManyToOne
	@JoinColumn(name = "patient_id",nullable = false) //patient is required and not nullable
	private Patient patient;
	
	@ManyToOne
	@JoinColumn(nullable = false)       // doctor is required and not nullable 
	private Doctor doctor;
}
