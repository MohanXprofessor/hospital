package com.HMS.HealthCare.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.HMS.HealthCare.entity.Doctor;
import com.HMS.HealthCare.repository.DoctorRepository;
@Service
public class DoctorServiceImp implements DoctorService{

	private final DoctorRepository doctorRepo;
	
	//Constructor Injection
	public DoctorServiceImp(DoctorRepository doctorRepo)
	{
		this.doctorRepo=doctorRepo;
	}
	
	
	@Override
    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepo.save(doctor);
    }

    @Override
    public Doctor getDoctorById(Long id) {
        return doctorRepo.findById(id).orElseThrow(() ->
            new RuntimeException("Doctor not found with ID: " + id));
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return doctorRepo.findAll();
    }

    @Override
    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
        Doctor existing = getDoctorById(id);
        existing.setName(updatedDoctor.getName());
        existing.setSpecialization(updatedDoctor.getSpecialization());
        existing.setPhone(updatedDoctor.getPhone());
        existing.setEmail(updatedDoctor.getEmail());
        existing.setGender(updatedDoctor.getGender());
        existing.setAddress(updatedDoctor.getAddress());
        existing.setQualification(updatedDoctor.getQualification());
        existing.setYearsOfExperience(updatedDoctor.getYearsOfExperience());
        existing.setProfileImageUrl(updatedDoctor.getProfileImageUrl());
        existing.setAbout(updatedDoctor.getAbout());
        existing.setActive(updatedDoctor.isActive());
        return doctorRepo.save(existing);
    }

    @Override
    public void deleteDoctor(Long id) {
    	doctorRepo.deleteById(id);
    }
}
