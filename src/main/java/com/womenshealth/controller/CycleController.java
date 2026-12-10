package com.womenshealth.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;

import com.womenshealth.dto.CycleRequestDTO;
import com.womenshealth.dto.CycleResponseDTO;
import com.womenshealth.dto.UpdateCycleEndDateRequestDTO;
import com.womenshealth.service.CycleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/cycles")
public class CycleController {
	private final CycleService cycleService;
	public CycleController(CycleService cycleService) {
		this.cycleService = cycleService;
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public CycleResponseDTO createCycle(@RequestBody @Valid CycleRequestDTO request, Authentication authentication) {
		return cycleService.createCycle(
				authentication.getName(), 
				request.getStartDate(), 
				request.getEndDate(), 
				request.getFlow(), 
				request.getNotes());
	}
	
	@GetMapping
	public List<CycleResponseDTO> getCycles(Authentication authentication) {
		return cycleService.getCycles(authentication.getName());
	}
	
	@PatchMapping("/{cycleId}/end-date")
	public CycleResponseDTO updateCycleEndDate(@PathVariable Long cycleId, @RequestBody UpdateCycleEndDateRequestDTO request, Authentication authentication) {
		return cycleService.updateCycleEndDate(authentication.getName(), cycleId, request.getEndDate());
	}
}
