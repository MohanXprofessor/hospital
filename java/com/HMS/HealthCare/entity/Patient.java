package com.HMS.HealthCare.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
public class Patient {

		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long patientId;

	    @NotBlank(message = "Patient name is required")
	    @Size(min = 2, max = 100, message = "Name should be between 2 and 100 characters")
	    private String name;

	    @NotNull(message = "Date of birth is required")
	    private LocalDate dob;

	    @NotBlank(message = "Gender is required")
	    @Pattern(regexp = "Male|Female|Other", message = "Gender must be Male, Female, or Other")
	    private String gender;

	    @NotBlank(message = "Phone number is required")
	    @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits")
	    private String phone;

	    @Email(message = "Invalid email address")
	    private String email;

	    @NotBlank(message = "Address is required")
	    private String address;

	    private boolean active = true;
}
