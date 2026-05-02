package com.example.employee_management.service;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.employee_management.entity.Department;
import com.example.employee_management.repository.DepartmentRepository;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    // CREATE
    @Autowired
    private DepartmentRepository departmentRepository;
    public Employee saveEmployee(Employee employee) {

        if (employee.getDepartment() != null && employee.getDepartment().getId() != null) {

            Long deptId = employee.getDepartment().getId();

            Department dept = departmentRepository.findById(deptId).orElse(null);

            employee.setDepartment(dept);
        }

        return employeeRepository.save(employee);
    }

    // READ
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // READ (by id)
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    // UPDATE
    public Employee updateEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee saveEmployeeWithDept(Employee employee, Long deptId) {

        Department dept = departmentRepository.findById(deptId).orElse(null);

        employee.setDepartment(dept);

        return employeeRepository.save(employee);
    }

    public List<Employee> getEmployeesWithDepartment() {
        return employeeRepository.getEmployeesWithDepartment();
    }
}