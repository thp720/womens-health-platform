package com.womenshealth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.womenshealth.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	boolean existsByEmail(String email);
	Optional<User> findByEmail(String email);
}
