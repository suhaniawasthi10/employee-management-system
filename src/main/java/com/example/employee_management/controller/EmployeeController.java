package com.example.employee_management.controller;

import com.example.employee_management.entity.Employee;
import com.example.employee_management.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.employee_management.service.DepartmentService;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentService departmentService;

    // SHOW ALL EMPLOYEES
    @GetMapping("/employees")
    public String listEmployees(Model model) {
        model.addAttribute("employees", employeeService.getEmployeesWithDepartment());
        return "employees";
    }

    // SHOW FORM
    @GetMapping("/employees/new")
    public String showForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "add-employee";
    }

    // SAVE EMPLOYEE
    @PostMapping("/employees")
    public String saveEmployee(
            @ModelAttribute Employee employee,
            @RequestParam("department.id") Long deptId) {

        employeeService.saveEmployeeWithDept(employee, deptId);

        return "redirect:/employees";
    }
}