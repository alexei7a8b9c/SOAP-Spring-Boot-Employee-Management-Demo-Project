package com.example.soapdemo.service;

import com.example.soapdemo.model.Employee;
import com.example.soapdemo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }

    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long id, Employee employeeDetails) {
        employeeDetails.setId(id);
        return employeeRepository.save(employeeDetails);
    }

    public boolean deleteEmployee(Long id) {
        return employeeRepository.deleteById(id);
    }

    public long getEmployeeCount() {
        return employeeRepository.count();
    }
}