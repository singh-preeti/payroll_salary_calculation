package com.payroll.payrollmanagement.service;

import com.payroll.payrollmanagement.dto.DepartmentRequestDTO;
import com.payroll.payrollmanagement.dto.DepartmentResponseDTO;
import com.payroll.payrollmanagement.exception.ResourceNotFoundException;
import com.payroll.payrollmanagement.model.Department;
import com.payroll.payrollmanagement.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    public DepartmentResponseDTO create(DepartmentRequestDTO dto) {
        Department dept = new Department(null, dto.getName(), dto.getLocation(), null);
        return toDTO(departmentRepository.save(dept));
    }

    @Override
    public DepartmentResponseDTO getById(Long id) {
        return toDTO(findById(id));
    }

    @Override
    public List<DepartmentResponseDTO> getAll() {
        return departmentRepository.findAll()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public DepartmentResponseDTO update(Long id, DepartmentRequestDTO dto) {
        Department dept = findById(id);
        dept.setName(dto.getName());
        dept.setLocation(dto.getLocation());
        return toDTO(departmentRepository.save(dept));
    }

    @Override
    public void delete(Long id) {
        departmentRepository.delete(findById(id));
    }

    // Helper: fetch department or throw 404
    private Department findById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
    }

    // Helper: map entity to DTO
    private DepartmentResponseDTO toDTO(Department dept) {
        return new DepartmentResponseDTO(dept.getId(), dept.getName(), dept.getLocation());
    }
}
