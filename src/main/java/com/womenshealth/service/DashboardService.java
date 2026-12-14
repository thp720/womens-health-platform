package com.womenshealth.service;

import java.util.List;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collections;
import org.springframework.stereotype.Service;
import com.womenshealth.dto.DashboardResponseDTO;
import com.womenshealth.entity.Cycle;
import com.womenshealth.entity.User;
import com.womenshealth.repository.CycleRepository;
import com.womenshealth.repository.UserRepository;
import com.womenshealth.exception.UserNotFoundException;

@Service
public class DashboardService {
	private final CycleRepository cycleRepository;
	private final UserRepository userRepository;
	
	public DashboardService(CycleRepository cycleRepository, UserRepository userRepository) {
		this.cycleRepository = cycleRepository;
		this.userRepository = userRepository;
	}
	
	public DashboardResponseDTO getDashboard(String email) {
		User user = userRepository.findByEmail(email)
				.orElseThrow(() ->new UserNotFoundException("User not found"));
		List<Cycle> cycles = cycleRepository.findByUserIdOrderByStartDateDesc(user.getId());
		cycles.sort(Comparator.comparing(Cycle::getStartDate));
		List<Integer> cycleLengths = new ArrayList<>();
		for(int i=0; i<cycles.size() - 1; i++) {
			LocalDate date1 = cycles.get(i).getStartDate();
			LocalDate date2 = cycles.get(i+1).getStartDate();
			int diff = (int)ChronoUnit.DAYS.between(date1, date2);
			cycleLengths.add(diff);
		}
		Double averageCycleLength = null;
		if(cycleLengths.size() >= 2) {
			int sum = cycleLengths.stream().mapToInt(Integer::intValue).sum();
			averageCycleLength = (double) sum / cycleLengths.size();
		}
		
		Integer shortestCycle = null;
		Integer longestCycle = null;
		if(!cycleLengths.isEmpty()) {
			shortestCycle = Collections.min(cycleLengths);
			longestCycle = Collections.max(cycleLengths);
		}
		
		List<Integer> periodLengths = new ArrayList<>();
		for(int i=0; i<cycles.size(); i++) {
			if(cycles.get(i).getEndDate() != null) {
				LocalDate date1 = cycles.get(i).getStartDate();
				LocalDate date2 = cycles.get(i).getEndDate();
				int diff = (int)ChronoUnit.DAYS.between(date1, date2) + 1;
				periodLengths.add(diff);
			}
		}
		Double averagePeriodLength = null;
		if(!periodLengths.isEmpty()) {
			int sum = periodLengths.stream().mapToInt(Integer::intValue).sum();
			averagePeriodLength = (double) sum / periodLengths.size();
		}
		
		LocalDate currentDate = LocalDate.now();
		String periodStatus = "NO_CYCLE_RECORDED";
		Integer currentCycleDay = null;
		LocalDate estimatedNextPeriodDate = null;
		if(!cycles.isEmpty()) {
			Cycle latestCycle = cycles.get(cycles.size()-1);
			if(latestCycle.getEndDate() == null) {
				periodStatus = "PERIOD_ONGOING";
			}
			else {
				periodStatus = "PERIOD_ENDED";
			}
			currentCycleDay = (int) ChronoUnit.DAYS.between(latestCycle.getStartDate(), currentDate) + 1;
			if(averageCycleLength != null) {
				estimatedNextPeriodDate = latestCycle.getStartDate().plusDays((long)Math.ceil(averageCycleLength));
			}
			if(latestCycle.getEndDate() != null && estimatedNextPeriodDate != null && estimatedNextPeriodDate.isBefore(currentDate)) {
				periodStatus = "MAY_BE_DELAYED";
				currentCycleDay = null;
			}
		}
		return new DashboardResponseDTO(
				currentDate,
				currentCycleDay,
				periodStatus,
				averageCycleLength,
				averagePeriodLength,
				shortestCycle,
				longestCycle,
				estimatedNextPeriodDate);
	}
}