package com.payroll.payrollmanagement.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EmployeeRequestDTO {

    @NotBlank(message = "Employee name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "Salary is required")
    @Min(value = 1, message = "Salary must be a positive value")
    private Double salary;

    @NotNull(message = "Department ID is required")
    private Long departmentId;
}
