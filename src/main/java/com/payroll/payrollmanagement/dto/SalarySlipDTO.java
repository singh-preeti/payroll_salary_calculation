package com.payroll.payrollmanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalarySlipDTO {
    private Long employeeId;
    private String employeeName;
    private String email;
    private String department;
    private Double annualSalary;
    private Double monthlySalary;
    private Double annualTax;
    private Double monthlyTax;
    private Double netAnnualSalary;
    private Double netMonthlySalary;
    private String taxSlab;
}
