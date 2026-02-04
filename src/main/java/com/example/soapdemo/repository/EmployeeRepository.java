package com.example.soapdemo.repository;

import com.example.soapdemo.model.Employee;
import org.springframework.stereotype.Repository;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class EmployeeRepository {

    private final List<Employee> employees = new ArrayList<>();

    @PostConstruct
    public void initData() {
        // Initialize with some sample data
        employees.add(new Employee(1L, "John", "Doe", "john.doe@example.com", "IT", "Software Engineer", 75000.0));
        employees.add(new Employee(2L, "Jane", "Smith", "jane.smith@example.com", "HR", "HR Manager", 65000.0));
        employees.add(new Employee(3L, "Bob", "Johnson", "bob.johnson@example.com", "Finance", "Accountant", 60000.0));
        employees.add(new Employee(4L, "Alice", "Williams", "alice.williams@example.com", "IT", "System Admin", 70000.0));
        employees.add(new Employee(5L, "Charlie", "Brown", "charlie.brown@example.com", "Sales", "Sales Manager", 80000.0));
    }

    public List<Employee> findAll() {
        return new ArrayList<>(employees);
    }

    public Optional<Employee> findById(Long id) {
        return employees.stream()
                .filter(employee -> employee.getId().equals(id))
                .findFirst();
    }

    public List<Employee> findByDepartment(String department) {
        return employees.stream()
                .filter(employee -> employee.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    public Employee save(Employee employee) {
        if (employee.getId() == null) {
            Long newId = employees.stream()
                    .mapToLong(Employee::getId)
                    .max()
                    .orElse(0L) + 1;
            employee.setId(newId);
        } else {
            employees.removeIf(e -> e.getId().equals(employee.getId()));
        }
        employees.add(employee);
        return employee;
    }

    public boolean deleteById(Long id) {
        return employees.removeIf(employee -> employee.getId().equals(id));
    }

    public long count() {
        return employees.size();
    }
}