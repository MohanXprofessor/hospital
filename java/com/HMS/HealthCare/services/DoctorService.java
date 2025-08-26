package com.HMS.HealthCare.services;

import java.util.List;

import com.HMS.HealthCare.entity.Doctor;

public interface DoctorService {
	
	Doctor saveDoctor(Doctor doctor);
	
    Doctor getDoctorById(Long id);
    
    List<Doctor> getAllDoctors();
    
    Doctor updateDoctor(Long id, Doctor doctor);
    
    void deleteDoctor(Long id);

}
