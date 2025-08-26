package com.HMS.HealthCare.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.HMS.HealthCare.entity.Appointment;
import com.HMS.HealthCare.entity.Doctor;
import com.HMS.HealthCare.entity.Patient;
import com.HMS.HealthCare.repository.AppointmentRepository;
import com.HMS.HealthCare.repository.DoctorRepository;
import com.HMS.HealthCare.repository.PatientRepository;
@Service
public class AppointmentSerImp implements AppointmentService{
	
	
	private final AppointmentRepository appointmentRepo;
	
    // Constructor Injection
	public AppointmentSerImp(AppointmentRepository appointmentRepo)
	{
		this.appointmentRepo=appointmentRepo;
	}
	
	@Autowired
	public DoctorRepository doctorRepo;

	@Autowired
	public PatientRepository patientrepo;
	
	
//	@Override
//    public Appointment createAppointment(Appointment appointment) {
//        return appointmentRepo.save(appointment);
//    }
	@Override
	public Appointment createAppointment(Appointment appointment) {
	    // Fetch real doctor from DB
	    Doctor doctor = doctorRepo.findById(appointment.getDoctor().getDoctorId())
	            .orElseThrow(() -> new RuntimeException("Doctor not found"));

	    // Fetch real patient from DB
	    Patient patient = patientrepo.findById(appointment.getPatient().getPatientId())
	            .orElseThrow(() -> new RuntimeException("Patient not found"));

	    appointment.setDoctor(doctor);
	    appointment.setPatient(patient);

	    return appointmentRepo.save(appointment);
	}

    @Override
    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepo.findById(id);
    }

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepo.findAll();
    }

    @Override
    public Appointment updateAppointment(Long id, Appointment appointment) {
        Appointment existing = appointmentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found with ID: " + id));

        existing.setDate(appointment.getDate());
        existing.setTime(appointment.getTime());
        existing.setStatus(appointment.getStatus());
        existing.setDoctor(appointment.getDoctor());
        existing.setPatient(appointment.getPatient());

        return appointmentRepo.save(existing);
    }

    @Override
    public void deleteAppointment(Long id) {
        if (!appointmentRepo.existsById(id)) {
            throw new RuntimeException("Appointment not found with ID: " + id);
        }
        appointmentRepo.deleteById(id);
    }



	
	
	

}
