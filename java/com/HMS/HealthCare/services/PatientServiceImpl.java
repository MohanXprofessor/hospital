package com.HMS.HealthCare.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.HMS.HealthCare.entity.Patient;
import com.HMS.HealthCare.exception.ResourceNotFoundException;
import com.HMS.HealthCare.repository.PatientRepository;

@Service
public class PatientServiceImpl implements PatientService {

	private final PatientRepository patientrepo;

    // Constructor Injection
    public PatientServiceImpl(PatientRepository patientrepo) {
        this.patientrepo = patientrepo;
    }
	
	@Override
	public Patient createPatient(Patient patient) {
		
		return patientrepo.save(patient);
	}

	@Override
	public Optional<Patient> getPatientById(Long id) {
	    return patientrepo.findById(id);
	}



	@Override
	public List<Patient> getAllPatients() {
		
		return patientrepo.findAll();
	}

	@Override
	public Patient updatePatient(Long id, Patient updatedPatient) {
	    // Fetch the existing patient
	    Patient existingPatient = patientrepo.findById(id)
	        .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));

	    // Update fields (you can modify which fields you allow to update)
	    existingPatient.setName(updatedPatient.getName());
	    existingPatient.setEmail(updatedPatient.getEmail());
	    existingPatient.setPhone(updatedPatient.getPhone());
	    existingPatient.setGender(updatedPatient.getGender());
	    existingPatient.setDob(updatedPatient.getDob());
	    existingPatient.setAddress(updatedPatient.getAddress());
	    // Add more fields as needed

	    // Save and return the updated entity
	    return patientrepo.save(existingPatient);
	}


	@Override
	public void deletePatient(Long id) {
	    Patient existing = patientrepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));
	    patientrepo.delete(existing);
	}


	

}
