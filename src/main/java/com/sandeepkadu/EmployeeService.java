package com.sandeepkadu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    
    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }
    
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
    
    public void initializeSampleData() {
        if (employeeRepository.count() == 0) {
            employeeRepository.save(new Employee("John", "Doe", "john.doe@company.com", "IT", 75000.0));
            employeeRepository.save(new Employee("Jane", "Smith", "jane.smith@company.com", "HR", 65000.0));
            employeeRepository.save(new Employee("Bob", "Johnson", "bob.johnson@company.com", "Finance", 80000.0));
            employeeRepository.save(new Employee("Alice", "Brown", "alice.brown@company.com", "IT", 72000.0));
            employeeRepository.save(new Employee("Charlie", "Wilson", "charlie.wilson@company.com", "Marketing", 68000.0));
        }
    }
}