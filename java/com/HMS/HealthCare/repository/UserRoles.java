package com.HMS.HealthCare.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HMS.HealthCare.enumm.Role;
import com.HMS.HealthCare.enumm.RoleName;

public interface UserRoles extends JpaRepository<Role, Long> {

	Optional<Role> findByName(RoleName name);
}
