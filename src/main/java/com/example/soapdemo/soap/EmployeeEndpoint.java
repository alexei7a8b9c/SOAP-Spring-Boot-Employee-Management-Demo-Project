package com.example.soapdemo.soap;

import com.example.soapdemo.model.Employee;
import com.example.soapdemo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.ArrayList;
import java.util.List;

@Endpoint
public class EmployeeEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/soapdemo/model";

    @Autowired
    private EmployeeService employeeService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getEmployeeRequest")
    @ResponsePayload
    public GetEmployeeResponse getEmployee(@RequestPayload GetEmployeeRequest request) {
        Long employeeId = request.getId();
        Employee employee = employeeService.getEmployeeById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeId));

        GetEmployeeResponse response = new GetEmployeeResponse();
        response.setEmployee(employee);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllEmployeesRequest")
    @ResponsePayload
    public GetAllEmployeesResponse getAllEmployees(@RequestPayload GetAllEmployeesRequest request) {
        List<Employee> employees = employeeService.getAllEmployees();

        GetAllEmployeesResponse response = new GetAllEmployeesResponse();
        response.getEmployees().addAll(employees);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createEmployeeRequest")
    @ResponsePayload
    public CreateEmployeeResponse createEmployee(@RequestPayload CreateEmployeeRequest request) {
        Employee employee = request.getEmployee();
        Employee createdEmployee = employeeService.createEmployee(employee);

        CreateEmployeeResponse response = new CreateEmployeeResponse();
        response.setEmployee(createdEmployee);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteEmployeeRequest")
    @ResponsePayload
    public DeleteEmployeeResponse deleteEmployee(@RequestPayload DeleteEmployeeRequest request) {
        Long employeeId = request.getId();
        boolean deleted = employeeService.deleteEmployee(employeeId);

        DeleteEmployeeResponse response = new DeleteEmployeeResponse();
        response.setSuccess(deleted);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getEmployeeCountRequest")
    @ResponsePayload
    public GetEmployeeCountResponse getEmployeeCount(@RequestPayload GetEmployeeCountRequest request) {
        long count = employeeService.getEmployeeCount();

        GetEmployeeCountResponse response = new GetEmployeeCountResponse();
        response.setCount(count);
        return response;
    }

    // Inner class for GetEmployeeRequest
    public static class GetEmployeeRequest {
        private Long id;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }
    }

    // Inner class for GetEmployeeResponse
    public static class GetEmployeeResponse {
        private Employee employee;

        public Employee getEmployee() {
            return employee;
        }

        public void setEmployee(Employee employee) {
            this.employee = employee;
        }
    }

    // Inner class for GetAllEmployeesRequest
    public static class GetAllEmployeesRequest {
        private String dummy;

        public String getDummy() {
            return dummy;
        }

        public void setDummy(String dummy) {
            this.dummy = dummy;
        }
    }

    // Inner class for GetAllEmployeesResponse
    public static class GetAllEmployeesResponse {
        private List<Employee> employees = new ArrayList<>();

        public List<Employee> getEmployees() {
            return employees;
        }

        public void setEmployees(List<Employee> employees) {
            this.employees = employees;
        }
    }

    // Inner class for CreateEmployeeRequest
    public static class CreateEmployeeRequest {
        private Employee employee;

        public Employee getEmployee() {
            return employee;
        }

        public void setEmployee(Employee employee) {
            this.employee = employee;
        }
    }

    // Inner class for CreateEmployeeResponse
    public static class CreateEmployeeResponse {
        private Employee employee;

        public Employee getEmployee() {
            return employee;
        }

        public void setEmployee(Employee employee) {
            this.employee = employee;
        }
    }

    // Inner class for DeleteEmployeeRequest
    public static class DeleteEmployeeRequest {
        private Long id;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }
    }

    // Inner class for DeleteEmployeeResponse
    public static class DeleteEmployeeResponse {
        private boolean success;

        public boolean isSuccess() {
            return success;
        }

        public void setSuccess(boolean success) {
            this.success = success;
        }
    }

    // Inner class for GetEmployeeCountRequest
    public static class GetEmployeeCountRequest {
        private String dummy;

        public String getDummy() {
            return dummy;
        }

        public void setDummy(String dummy) {
            this.dummy = dummy;
        }
    }

    // Inner class for GetEmployeeCountResponse
    public static class GetEmployeeCountResponse {
        private Long count;

        public Long getCount() {
            return count;
        }

        public void setCount(Long count) {
            this.count = count;
        }
    }
}