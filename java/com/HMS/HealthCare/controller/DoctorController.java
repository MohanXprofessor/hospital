package com.HMS.HealthCare.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.HMS.HealthCare.entity.Doctor;
import com.HMS.HealthCare.services.DoctorService;

import jakarta.validation.Valid;
@RestController
@RequestMapping("/doctors") // Base URL
public class DoctorController {
	
	private final DoctorService doctorservice;
	
	public DoctorController(DoctorService doctorservice)
	{
		this.doctorservice=doctorservice;
	}
	
	 @GetMapping
	  public String gre()
	  {
		  return "WELCOME DOCTOR PAGE";
	  }
	

	@PostMapping("/create")
    public ResponseEntity<Doctor> createDoctor(@Valid @RequestBody Doctor doctor) {
        return ResponseEntity.ok(doctorservice.saveDoctor(doctor));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getDoctor(@PathVariable Long id) {
        return ResponseEntity.ok(doctorservice.getDoctorById(id));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        return ResponseEntity.ok(doctorservice.getAllDoctors());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Doctor> updateDoctor(@PathVariable Long id, @Valid @RequestBody Doctor doctor) {
        return ResponseEntity.ok(doctorservice.updateDoctor(id, doctor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
    	doctorservice.deleteDoctor(id);
        return ResponseEntity.noContent().build();
        
    }
}
