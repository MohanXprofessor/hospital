package com.HMS.HealthCare.services;

import java.util.List;
import java.util.Optional;

import com.HMS.HealthCare.entity.Patient;

public interface PatientService {
	
	 	public Patient createPatient(Patient patient);
	 	
	 	public  Optional<Patient> getPatientById(Long id);
	    
	 	public  List<Patient> getAllPatients();
	    
	    public Patient updatePatient(Long id, Patient patient);
	    
	    public void deletePatient(Long id);


}
