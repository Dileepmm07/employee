package com.example.employee_management.dto;

import jakarta.validation.constraints.*;

public class EmployeeRequest {
    @NotBlank
    @Size(min = 2, max = 50)
    private String name;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    @Size(max = 30)
    private String department;

    @Positive
    private Double salary;

	public EmployeeRequest(@NotBlank @Size(min = 2, max = 50) String name, @Email @NotBlank String email,
			@NotBlank @Size(max = 30) String department, @Positive Double salary) {
		super();
		this.name = name;
		this.email = email;
		this.department = department;
		this.salary = salary;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

    // getters and setters
}