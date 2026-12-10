package com.womenshealth.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.womenshealth.entity.Cycle;

public interface CycleRepository extends JpaRepository<Cycle, Long>{
	List<Cycle> findByUserIdOrderByStartDateDesc(Long userId);
	Optional<Cycle> findByUserIdAndEndDateIsNull(Long userId);
	Optional<Cycle> findByIdAndUserId(Long id, Long userId);
}