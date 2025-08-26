package com.HMS.HealthCare.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.HMS.HealthCare.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
		


}
