package com.payroll.payrollmanagement.controller;

import com.payroll.payrollmanagement.dto.*;
import com.payroll.payrollmanagement.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@Tag(name = "Employee APIs", description = "CRUD operations and payroll features for employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    @Operation(summary = "Create a new employee")
    public ResponseEntity<EmployeeResponseDTO> create(@Valid @RequestBody EmployeeRequestDTO dto) {
        return new ResponseEntity<>(employeeService.create(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get employee by ID")
    public ResponseEntity<EmployeeResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getById(id));
    }

    @GetMapping
    @Operation(summary = "Get all employees")
    public ResponseEntity<List<EmployeeResponseDTO>> getAll() {
        return ResponseEntity.ok(employeeService.getAll());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update employee by ID")
    public ResponseEntity<EmployeeResponseDTO> update(@PathVariable Long id,
                                                      @Valid @RequestBody EmployeeRequestDTO dto) {
        return ResponseEntity.ok(employeeService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete employee by ID")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        employeeService.delete(id);
        return ResponseEntity.ok("Employee deleted successfully");
    }

    @GetMapping("/{id}/tax")
    @Operation(summary = "Calculate income tax for an employee (Indian New Tax Regime)")
    public ResponseEntity<TaxResponseDTO> calculateTax(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.calculateTax(id));
    }

    @GetMapping("/{id}/salary-slip")
    @Operation(summary = "Generate salary slip for an employee")
    public ResponseEntity<SalarySlipDTO> getSalarySlip(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getSalarySlip(id));
    }
}
