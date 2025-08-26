package com.HMS.HealthCare.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Entity
@Data
public class Doctor {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long doctorId;

	    @NotBlank(message = "Name is required")
	    private String name;

	    @NotBlank(message = "Specialization is required")
	    private String specialization;

	    @NotBlank(message = "Phone is required")
	    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid phone number")
	    private String phone;

	    @NotBlank(message = "Email is required")
	    @Email(message = "Invalid email format")
	    private String email;

	    

	    @NotBlank(message = "Gender is required")
	    private String gender;

	    @NotBlank(message = "Address is required")
	    private String address;

	    @NotBlank(message = "Qualification is required")
	    private String qualification;

	    @NotBlank(message = "Years of experience is required")
	    private String yearsOfExperience;

	    private String profileImageUrl;  // Optional: to store image URL or path

	    @Column(length = 1000)
	    private String about;  // Description or bio about the doctor

	    private boolean active = true; 
}
