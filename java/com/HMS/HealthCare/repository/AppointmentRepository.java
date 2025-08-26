package com.HMS.HealthCare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HMS.HealthCare.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}
