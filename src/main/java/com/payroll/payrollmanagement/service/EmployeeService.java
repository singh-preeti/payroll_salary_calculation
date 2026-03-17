package com.payroll.payrollmanagement.service;

import com.payroll.payrollmanagement.dto.EmployeeRequestDTO;
import com.payroll.payrollmanagement.dto.EmployeeResponseDTO;
import com.payroll.payrollmanagement.dto.SalarySlipDTO;
import com.payroll.payrollmanagement.dto.TaxResponseDTO;

import java.util.List;

public interface EmployeeService {
    EmployeeResponseDTO create(EmployeeRequestDTO dto);
    EmployeeResponseDTO getById(Long id);
    List<EmployeeResponseDTO> getAll();
    EmployeeResponseDTO update(Long id, EmployeeRequestDTO dto);
    void delete(Long id);
    TaxResponseDTO calculateTax(Long id);
    SalarySlipDTO getSalarySlip(Long id);
}
