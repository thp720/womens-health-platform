package com.womenshealth.dto;

import java.time.LocalDate;

public class UpdateCycleEndDateRequestDTO {
	private LocalDate endDate;
	
	public UpdateCycleEndDateRequestDTO() {}
	
	public LocalDate getEndDate() {
		return this.endDate;
	}
	
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
}
