package com.womenshealth.dto;

import java.time.LocalDate;

public class CycleResponseDTO {
	private Long id;
	private LocalDate startDate;
	private LocalDate endDate;
	private String flow;
	private String notes;
	
	public CycleResponseDTO(Long id, LocalDate startDate, LocalDate endDate, String flow, String notes) {
		this.id = id;
		this.startDate = startDate;
		this.endDate = endDate;
		this.flow = flow;
		this.notes = notes;
	}
	
	public Long getId() {
		return this.id;
	}
	
	public LocalDate getStartDate() {
		return this.startDate;
	}
	
	public LocalDate getEndDate() {
		return this.endDate;
	}
	
	public String getFlow() {
		return this.flow;
	}
	
	public String getNotes() {
		return this.notes;
	}
}
