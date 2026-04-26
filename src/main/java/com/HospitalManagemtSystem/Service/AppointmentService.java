package com.HospitalManagemtSystem.Service;

import java.time.LocalDateTime;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HospitalManagemtSystem.Repository.AppointmentRepository;
import com.HospitalManagemtSystem.Repository.DoctorRepository;
import com.HospitalManagemtSystem.Repository.PatientRepository;
import com.HospitalManagemtSystem.entity.Appointment;
import com.HospitalManagemtSystem.entity.Doctor;
import com.HospitalManagemtSystem.entity.Patient;

@Service
public class AppointmentService {
	
	@Autowired
	private AppointmentRepository appointmentRepository;
	
	@Autowired
	private PatientRepository patientRepository;
	
	@Autowired
	private DoctorRepository doctorRepository;
	
	
	//-------------Get all the appointments----------------------------------------------------------------------------------//
	public List<Appointment> getAllAppointments(){
		return appointmentRepository.findAll();
	}
	
	//-------------Get appointments by patientId------------------------------------------------------------------------------//
	public List<Appointment> getAppointmentsByPatientId(Long patientId){
		return appointmentRepository.findByPatientId(patientId);
	}
	
	//------------Get appointments by doctorId---------------------------------------------------------------------------------//
	public List<Appointment> getAppointmentsByDoctorId(Long doctorId){
		return appointmentRepository.findByDoctorId(doctorId);
	}
	
	//------------Create a new appointment(patientId,DoctorId)----------------------------------------------------------------------//
	public Appointment createAppointment(Appointment appointment,Long PatienttId,Long DoctorId) {
		
		//-------- Fetch the patient id (for booking the appointment)
		Patient patient = patientRepository.findById(PatienttId).orElseThrow(()-> new RuntimeException("Patient not found..."));
		
		//-------- Fetch the doctor id(to assign the patient appointment)
		Doctor doctor = doctorRepository.findById(DoctorId).orElseThrow(()-> new RuntimeException("Doctor not found...."));
		
		 
		//-------- Time Conflict Check (30 min window)
		    LocalDateTime appointmentTime = appointment.getAppointmentTime();

		    LocalDateTime start = appointmentTime.minusMinutes(30);
		    LocalDateTime end = appointmentTime.plusMinutes(30);

		    List<Appointment> conflicts = appointmentRepository.findConflictingAppointments(doctor, start, end);

		    if (!conflicts.isEmpty()) {
		        throw new RuntimeException("Doctor already has appointment in this time slot wait for 30 min..");
		    }
		
		//--------- book the appointment by (setting the patientId and DoctorId)-----    
		appointment.setPatient(patient);
		appointment.setDoctor(doctor);
	
		return appointmentRepository.save(appointment);
	}
	
	//--------------Update the appointment(rescheduling or reassigning to the doctor)--------------------------//
	public Appointment updateAppointment(Long appointmentId,Long newDoctorId,LocalDateTime newTime) {
		
		//------------ Fetch existing appointment
	    Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow(() -> new RuntimeException("Appointment not found.."));
	    
	    //---------------- Fetch new doctor
	    Doctor newDoctor = doctorRepository.findById(newDoctorId).orElseThrow(() -> new RuntimeException("Doctor not found...."));
	    
        //------------------- Prevent unnecessary update
	    if (appointment.getDoctor().getId().equals(newDoctorId) && appointment.getAppointmentTime().equals(newTime)) {
	        throw new RuntimeException("No changes provided...");
	    }
	    
	    //-------------------- TIME CONFLICT CHECK (same as CREATE)
	    LocalDateTime start = newTime.minusMinutes(30);
	    LocalDateTime end = newTime.plusMinutes(30);

	    List<Appointment> conflicts = appointmentRepository.findConflictingAppointments(newDoctor, start, end);
	    
	    //--------------------- Remove current appointment from conflict list
	    conflicts.removeIf(a -> a.getId().equals(appointmentId));
	    
	    if (!conflicts.isEmpty()) {
	        throw new RuntimeException("Doctor already booked in this time slot......");  
	    }
	    
	    //-------------------------- UPDATE VALUES
	    appointment.setDoctor(newDoctor);
	    appointment.setAppointmentTime(newTime);

	    return appointmentRepository.save(appointment);
	}
	
	//------------------Delete the appointment(appointmentId)-------------------------------------------------//
	public void deleteAppointment(Long appointmentId) {
		
		//----- check if appointment exists
		Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow(()-> new RuntimeException("Appointment not found"));
		
		appointmentRepository.delete(appointment);
		
	}
	
}
