package com.HospitalManagemtSystem.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.HospitalManagemtSystem.entity.Appointment;
import com.HospitalManagemtSystem.entity.Doctor;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
	
	//----------------Time Range Query(given time t -> check existing appointment between (T-30 min to T+30 min))
	@Query("SELECT a FROM Appointment a WHERE a.doctor = :doctor AND " +
		       "a.appointmentTime BETWEEN :start AND :end")
	List<Appointment> findConflictingAppointments(@Param("doctor") Doctor doctor, @Param("start") LocalDateTime start,
	        									  @Param("end") LocalDateTime end);
	
	//--------------- Fetching the appointment details using PatientId--------------//
	List<Appointment> findByPatientId(Long patientId);
	
	//--------------- Fetching the appointment details using DoctorId--------------//
	List<Appointment> findByDoctorId(Long doctorId);
}
