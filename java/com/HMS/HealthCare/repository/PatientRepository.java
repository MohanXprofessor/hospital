package com.HMS.HealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HMS.HealthCare.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
	
	

}
