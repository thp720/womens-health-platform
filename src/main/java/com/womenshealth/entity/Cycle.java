package com.womenshealth.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "cycles")
public class Cycle {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;
	
	@Column(name = "start_date", nullable = false)
	private LocalDate startDate;
	
	@Column(name = "end_date")
	private LocalDate endDate;
	
	@Column(name = "flow")
	private String flow;
	
	@Column(name = "notes")
	private String notes;
	
	public Cycle(User user, LocalDate startDate, LocalDate endDate, String flow, String notes) {
		this.user = user;
		this.startDate = startDate;
		this.endDate = endDate;
		this.flow = flow;
		this.notes = notes;
	}
	
	protected Cycle() {}
	
	public Long getId() {
		return this.id;
	}
	
	public User getUser() {
		return this.user;
	}
	
	public LocalDate getStartDate() {
		return this.startDate;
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
	
	public String getNotes() {
		return this.notes;
	}
}
