package com.HospitalManagemtSystem.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.HospitalManagemtSystem.Service.AppointmentService;
import com.HospitalManagemtSystem.entity.Appointment;

@RestController
@RequestMapping("/appointments")
public class AppointMentController {
	
	@Autowired
	private AppointmentService appointmentService;
	
	
	//--------------------Read all the appointments details--------------------------------------------//
	@GetMapping("/all")
	public ResponseEntity<List<Appointment>> getAllApointments(){
		List<Appointment> list = appointmentService.getAllAppointments();
		return ResponseEntity.ok(list);
	}
	
	//------------------- Read all the appointments through patient id--------------------------------//
	@GetMapping("/patient/{patientId}")
	public List<Appointment> getAppointmentsByPatientId(@PathVariable Long patientId){
		 return appointmentService.getAppointmentsByPatientId(patientId);
		
	}
	
	//------------------- Read all the appointment through doctor id----------------------------------//
	@GetMapping("/doctor/{doctorId}")
	public List<Appointment> getAppointmentsByDoctorId(@PathVariable Long doctorId){
		 return appointmentService.getAppointmentsByDoctorId(doctorId);
	}
	
	
	//-------------------- Create the new appointment----------------------------------------------------//
	@PostMapping("/create")                         // /appointments/create?patientId=12&doctorId=10
	public ResponseEntity<?> createAppointment(
	        @RequestBody Appointment appointment,
	        @RequestParam Long patientId,
	        @RequestParam Long doctorId){

	    try {
	        Appointment saved = appointmentService.createAppointment(appointment, patientId, doctorId);

	        return ResponseEntity.status(201).body(saved); //- Appointment created

	    } catch (RuntimeException e) {

	        return ResponseEntity.badRequest().body(e.getMessage()); // Error message
	    }
	}
	
	//------------------------- Update the appointment(reschedule the appointment or reassign to the doctor)------//
	/*
	 * case 1 -> Reschedule (same doctor , new Time)
	 * case 2 -> Reassign(new doctor,same time)
	 * case 3 -> change both (new doctor , new time)
	 */
	@PutMapping("/update/{appointmentId}")                // /appointments/update/7?doctorId=5&time=2026-04-10T12:30:00
	public ResponseEntity<?> updateAppointment(@PathVariable Long appointmentId,@RequestParam Long doctorId,
												@RequestParam String time) {
		try {
			LocalDateTime newTime = LocalDateTime.parse(time);
			Appointment updated = appointmentService.updateAppointment(appointmentId,doctorId,newTime);
			return ResponseEntity.ok(updated);
		}
		catch (RuntimeException e) {

	        return ResponseEntity.badRequest().body(e.getMessage()); // Error message
	    }
	}
	
	//------------------------- Delete the appointment(using the appointmentId)-------------------------------------//
	@DeleteMapping("/delete/{appointmentId}")
	public ResponseEntity<?> deleteAppointment(@PathVariable Long appointmentId){
		try {
			appointmentService.deleteAppointment(appointmentId);
			return ResponseEntity.ok("Appointment deleted successfully..");
		}
		catch(RuntimeException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
		
	}
	
}
