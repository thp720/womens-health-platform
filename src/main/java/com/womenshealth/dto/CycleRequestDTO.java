package com.womenshealth.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public class CycleRequestDTO {
	
	@NotNull(message = "Start date is required")
	private LocalDate startDate;
	private LocalDate endDate;
	private String flow;
	private String notes;
	
	public CycleRequestDTO() {}
	
	public LocalDate getStartDate() {
		return this.startDate;
	}
	
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	
	public LocalDate getEndDate() {
		return this.endDate;
	}
	
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	
	public String getFlow() {
		return this.flow;
	}
	
	public void setFlow(String flow) {
		this.flow = flow;
	}
	
	public String getNotes() {
		return this.notes;
	}
	
	public void setNotes(String notes) {
		this.notes = notes;
	}
}
