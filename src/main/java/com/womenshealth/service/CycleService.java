package com.womenshealth.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

import org.springframework.stereotype.Service;

import com.womenshealth.dto.CycleResponseDTO;
import com.womenshealth.entity.Cycle;
import com.womenshealth.entity.User;
import com.womenshealth.exception.UserNotFoundException;
import com.womenshealth.repository.CycleRepository;
import com.womenshealth.repository.UserRepository;

@Service
public class CycleService {

	private final CycleRepository cycleRepository;
	private final UserRepository userRepository;
	
	public CycleService(CycleRepository cycleRepository, UserRepository userRepository) {
		this.cycleRepository = cycleRepository;
		this.userRepository = userRepository;
	}
	
	public CycleResponseDTO createCycle(String email, LocalDate startDate, LocalDate endDate, String flow, String notes) {
		User user = userRepository.findByEmail(email)
				.orElseThrow(() -> new UserNotFoundException("User not found"));
		if(cycleRepository.findByUserIdAndEndDateIsNull(user.getId()).isPresent()) {
			throw new IllegalArgumentException("You already have an ongoing period. Please update your existing period first");
		}
		if(startDate.isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("Start date cannot be in the future");
		}
		if(endDate != null && endDate.isBefore(startDate)) {
			throw new IllegalArgumentException("End date cannot be before start date");
		}
		if(endDate != null && endDate.isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("End date cannot be in the future");
		}
		List<Cycle> existingCycles = cycleRepository.findByUserIdOrderByStartDateDesc(user.getId());
		for(Cycle cycle : existingCycles) {
			if((startDate.isBefore(cycle.getEndDate()) ||
				startDate.isEqual(cycle.getEndDate()))
					&&
				(endDate == null ||
				 endDate.isAfter(cycle.getStartDate()) ||
				 endDate.isEqual(cycle.getStartDate()))) {
				throw new IllegalArgumentException("Your period dates are overlapping");
			}
		}
		List<String> allowedFlows = Arrays.asList("Light","Medium","Heavy");
		String normalFlow = null;
		if(flow != null) {
			normalFlow = allowedFlows.stream()
					.filter(allowedFlow -> allowedFlow.equalsIgnoreCase(flow))
					.findFirst()
					.orElseThrow(() -> new IllegalArgumentException("Invalid flow value"));
		}
		Cycle cycle = new Cycle(user, startDate, endDate, normalFlow, notes);
		Cycle savedCycle = cycleRepository.save(cycle);
		return new CycleResponseDTO(
				savedCycle.getId(),
				savedCycle.getStartDate(),
				savedCycle.getEndDate(),
				savedCycle.getFlow(),
				savedCycle.getNotes());
	}
	
	public List<CycleResponseDTO> getCycles(String email) {
		User user = userRepository.findByEmail(email)
				.orElseThrow(() -> new UserNotFoundException("User not found"));
		List<Cycle> cycles = cycleRepository.findByUserIdOrderByStartDateDesc(user.getId());
		List<CycleResponseDTO> responses = new ArrayList<>();
		for(Cycle cycle : cycles) {
			responses.add(new CycleResponseDTO(
					cycle.getId(),
					cycle.getStartDate(),
					cycle.getEndDate(),
					cycle.getFlow(),
					cycle.getNotes()));
		}
		return responses;
	}
}
