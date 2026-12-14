package com.womenshealth.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.womenshealth.dto.DashboardResponseDTO;
import com.womenshealth.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {
	private final DashboardService dashboardService;
	public DashboardController(DashboardService dashboardService) {
		this.dashboardService = dashboardService;
	}
	
	@GetMapping
	public DashboardResponseDTO getDashboard(Authentication authentication) {
		return dashboardService.getDashboard(authentication.getName());
	}
}