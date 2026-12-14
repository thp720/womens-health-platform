package com.womenshealth.dto;

import java.time.LocalDate;

public class DashboardResponseDTO {
	private LocalDate currentDate;
	private Integer currentCycleDay;
	private String periodStatus;
	private Double averageCycleLength;
	private Double averagePeriodLength;
	private Integer shortestCycle;
	private Integer longestCycle;
	private LocalDate estimatedNextPeriodDate;
	
	public DashboardResponseDTO(LocalDate currentDate,Integer currentCycleDay,String periodStatus,Double averageCycleLength,
			Double averagePeriodLength,Integer shortestCycle,Integer longestCycle,LocalDate estimatedNextPeriodDate) {
		this.currentDate = currentDate;
		this.currentCycleDay = currentCycleDay;
		this.periodStatus = periodStatus;
		this.averageCycleLength = averageCycleLength;
		this.averagePeriodLength = averagePeriodLength;
		this.shortestCycle = shortestCycle;
		this.longestCycle = longestCycle;
		this.estimatedNextPeriodDate = estimatedNextPeriodDate;
	}
	
	public LocalDate getCurrentDate() {
		return this.currentDate;
	}
	
	public Integer getCurrentCycleDay() {
		return this.currentCycleDay;
	}
	
	public String getPeriodStatus() {
		return this.periodStatus;
	}
	
	public Double getAverageCycleLength() {
		return this.averageCycleLength;
	}
	
	public Double getAveragePeriodLength() {
		return this.averagePeriodLength;
	}
	
	public Integer getShortestCycle() {
		return this.shortestCycle;
	}
	
	public Integer getLongestCycle() {
		return this.longestCycle;
	}
	
	public LocalDate getEstimatedNextPeriodDate() {
		return this.estimatedNextPeriodDate;
	}
}