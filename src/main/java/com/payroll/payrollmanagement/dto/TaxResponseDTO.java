package com.payroll.payrollmanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaxResponseDTO {
    private Long employeeId;
    private String employeeName;
    private Double annualSalary;
    private Double taxAmount;
    private Double netSalary;
    private String taxSlab;
}
