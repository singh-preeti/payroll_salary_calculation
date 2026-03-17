package com.payroll.payrollmanagement;

import com.payroll.payrollmanagement.model.Department;
import com.payroll.payrollmanagement.model.Employee;
import com.payroll.payrollmanagement.repository.DepartmentRepository;
import com.payroll.payrollmanagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PayrollManagementApplication {
    @Autowired
      DepartmentRepository deptRepo;
    @Autowired
      EmployeeRepository empRepo;
    public static void main(String[] args) {
        SpringApplication.run(PayrollManagementApplication.class, args);
    }

    // Loads sample data into H2 on startup
    @Bean
    CommandLineRunner initDb( ) {
        return args -> {
            Department engineering = deptRepo.save(new Department(1L, "Engineering", "Bangalore", null));
            Department hr = deptRepo.save(new Department(2L, "Human Resources", "Mumbai", null));
            Department finance = deptRepo.save(new Department(3L, "Finance", "Delhi", null));

            empRepo.save(new Employee(1L, "Prashil Singh", "prashil@company.com", 1500000.0, engineering));
            empRepo.save(new Employee(2L, "Ananya Sharma", "ananya@company.com", 800000.0, engineering));
//            empRepo.save(new Employee(null, "Rohit Verma", "rohit@company.com", 1200000.0, hr));
//            empRepo.save(new Employee(null, "Sneha Patil", "sneha@company.com", 600000.0, hr));
//            empRepo.save(new Employee(null, "Karan Mehta", "karan@company.com", 2500000.0, finance));

            System.out.println("✅ Sample data loaded successfully!");
        };
    }
}
