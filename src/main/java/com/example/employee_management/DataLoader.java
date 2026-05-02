package com.example.employee_management;

import com.example.employee_management.entity.Department;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.repository.DepartmentRepository;
import com.example.employee_management.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(DepartmentRepository departmentRepository,
                               EmployeeRepository employeeRepository) {

        return args -> {

            // Create Departments
            Department d1 = new Department("HR", "Bangalore");
            Department d2 = new Department("IT", "Hyderabad");
            Department d3 = new Department("Finance", "Delhi");

            departmentRepository.save(d1);
            departmentRepository.save(d2);
            departmentRepository.save(d3);


            // Create Employees properly

            Employee e1 = new Employee("Suhani", "suhani@gmail.com", 50000);
            e1.setDepartment(d1);

            Employee e2 = new Employee("Rahul", "rahul@gmail.com", 60000);
            e2.setDepartment(d2);

            Employee e3 = new Employee("Aman", "aman@gmail.com", 55000);
            e3.setDepartment(d2);

            Employee e4 = new Employee("Neha", "neha@gmail.com", 52000);
            e4.setDepartment(d1);

            Employee e5 = new Employee("Riya", "riya@gmail.com", 58000);
            e5.setDepartment(d3);

            Employee e6 = new Employee("Karan", "karan@gmail.com", 61000);
            e6.setDepartment(d2);

            Employee e7 = new Employee("Priya", "priya@gmail.com", 53000);
            e7.setDepartment(d1);

            Employee e8 = new Employee("Arjun", "arjun@gmail.com", 62000);
            e8.setDepartment(d3);

            Employee e9 = new Employee("Meena", "meena@gmail.com", 54000);
            e9.setDepartment(d1);

            Employee e10 = new Employee("Vikram", "vikram@gmail.com", 57000);
            e10.setDepartment(d2);

            // Save all
            employeeRepository.save(e1);
            employeeRepository.save(e2);
            employeeRepository.save(e3);
            employeeRepository.save(e4);
            employeeRepository.save(e5);
            employeeRepository.save(e6);
            employeeRepository.save(e7);
            employeeRepository.save(e8);
            employeeRepository.save(e9);
            employeeRepository.save(e10);
        };
    }
}