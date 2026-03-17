package com.payroll.payrollmanagement.service;

import com.payroll.payrollmanagement.dto.DepartmentRequestDTO;
import com.payroll.payrollmanagement.dto.DepartmentResponseDTO;

import java.util.List;

public interface DepartmentService {
    DepartmentResponseDTO create(DepartmentRequestDTO dto);
    DepartmentResponseDTO getById(Long id);
    List<DepartmentResponseDTO> getAll();
    DepartmentResponseDTO update(Long id, DepartmentRequestDTO dto);
    void delete(Long id);
}
