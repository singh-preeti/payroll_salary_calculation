package com.payroll.payrollmanagement.service;

import com.payroll.payrollmanagement.dto.*;
import com.payroll.payrollmanagement.exception.ResourceNotFoundException;
import com.payroll.payrollmanagement.model.Department;
import com.payroll.payrollmanagement.model.Employee;
import com.payroll.payrollmanagement.repository.DepartmentRepository;
import com.payroll.payrollmanagement.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public EmployeeResponseDTO create(EmployeeRequestDTO dto) {
        Department dept = findDepartmentById(dto.getDepartmentId());
        Employee emp = new Employee(null, dto.getName(), dto.getEmail(), dto.getSalary(), dept);
        return toDTO(employeeRepository.save(emp));
    }

    @Override
    public EmployeeResponseDTO getById(Long id) {
        return toDTO(findEmployeeById(id));
    }

    @Override
    public List<EmployeeResponseDTO> getAll() {
        return employeeRepository.findAll()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public EmployeeResponseDTO update(Long id, EmployeeRequestDTO dto) {
        Employee emp = findEmployeeById(id);
        Department dept = findDepartmentById(dto.getDepartmentId());
        emp.setName(dto.getName());
        emp.setEmail(dto.getEmail());
        emp.setSalary(dto.getSalary());
        emp.setDepartment(dept);
        return toDTO(employeeRepository.save(emp));
    }

    @Override
    public void delete(Long id) {
        employeeRepository.delete(findEmployeeById(id));
    }

    @Override
    public TaxResponseDTO calculateTax(Long id) {
        Employee emp = findEmployeeById(id);
        double salary = emp.getSalary();
        double tax = computeTax(salary);
        double netSalary = salary - tax;
        String slab = getTaxSlab(salary);
        return new TaxResponseDTO(emp.getId(), emp.getName(), salary, tax, netSalary, slab);
    }

    @Override
    public SalarySlipDTO getSalarySlip(Long id) {
        Employee emp = findEmployeeById(id);
        double salary = emp.getSalary();
        double annualTax = computeTax(salary);
        double netAnnual = salary - annualTax;
        return new SalarySlipDTO(
                emp.getId(),
                emp.getName(),
                emp.getEmail(),
                emp.getDepartment().getName(),
                salary,
                round(salary / 12),
                annualTax,
                round(annualTax / 12),
                netAnnual,
                round(netAnnual / 12),
                getTaxSlab(salary)
        );
    }

    // ─── Tax Calculation: Indian New Tax Regime (FY 2024-25) ───────────────────

    private double computeTax(double salary) {
        // Rebate: if salary <= 12,00,000 → tax = 0
        if (salary <= 1200000) return 0;

        double tax = 0;

        // Slab 1: 0 – 4,00,000 → 0%
        // Slab 2: 4,00,001 – 8,00,000 → 5%
        if (salary > 400000) {
            tax += Math.min(salary - 400000, 400000) * 0.05;
        }
        // Slab 3: 8,00,001 – 12,00,000 → 10%
        if (salary > 800000) {
            tax += Math.min(salary - 800000, 400000) * 0.10;
        }
        // Slab 4: 12,00,001 – 16,00,000 → 15%
        if (salary > 1200000) {
            tax += Math.min(salary - 1200000, 400000) * 0.15;
        }
        // Slab 5: 16,00,001 – 20,00,000 → 20%
        if (salary > 1600000) {
            tax += Math.min(salary - 1600000, 400000) * 0.20;
        }
        // Slab 6: 20,00,001 – 24,00,000 → 25%
        if (salary > 2000000) {
            tax += Math.min(salary - 2000000, 400000) * 0.25;
        }
        // Slab 7: Above 24,00,000 → 30%
        if (salary > 2400000) {
            tax += (salary - 2400000) * 0.30;
        }

        return round(tax);
    }

    private String getTaxSlab(double salary) {
        if (salary <= 400000)  return "0% (Up to ₹4,00,000)";
        if (salary <= 800000)  return "5% (₹4,00,001 – ₹8,00,000)";
        if (salary <= 1200000) return "10% (₹8,00,001 – ₹12,00,000) - Rebate Applied (Tax = 0)";
        if (salary <= 1600000) return "15% (₹12,00,001 – ₹16,00,000)";
        if (salary <= 2000000) return "20% (₹16,00,001 – ₹20,00,000)";
        if (salary <= 2400000) return "25% (₹20,00,001 – ₹24,00,000)";
        return "30% (Above ₹24,00,000)";
    }

    // ─── Helpers ───────────────────────────────────────────────────────────────

    private Employee findEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }

    private Department findDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
    }

    private EmployeeResponseDTO toDTO(Employee emp) {
        return new EmployeeResponseDTO(
                emp.getId(),
                emp.getName(),
                emp.getEmail(),
                emp.getSalary(),
                emp.getDepartment().getName(),
                emp.getDepartment().getLocation()
        );
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
