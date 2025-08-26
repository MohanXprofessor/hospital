package com.HMS.HealthCare.services;

import java.util.List;
import java.util.Optional;

import com.HMS.HealthCare.entity.Appointment;

public interface AppointmentService {
	

	
	
	public Appointment createAppointment(Appointment appointment);
	
	public Optional<Appointment> getAppointmentById(Long id);

	public List<Appointment> getAllAppointments();

	public Appointment updateAppointment(Long id, Appointment appointment);

	public void deleteAppointment(Long id);
	}



