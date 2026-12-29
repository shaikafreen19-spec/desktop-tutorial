package com.excelr;

import java.util.ArrayList;

public class EmployeeService {

    ArrayList<Employee> employees = new ArrayList<>();

    // Add Employee
    public void addEmployee(Employee emp) {
        employees.add(emp);
        System.out.println("Employee Added Successfully!");
    }

    // View Employee
    public void displayEmployees() {
        for (Employee emp : employees) {
            emp.display();
        }
    }

    // Search Employee
    public void searchEmployee(int id) {
        for (Employee emp : employees) {
            if (emp.id == id) {
                emp.display();
                return;
            }
        }
        System.out.println("Employee Not Found!");
    }

    // Update Employee
    public void updateEmployee(int id, String name, double salary) {
        for (Employee emp : employees) {
            if (emp.id == id) {
                emp.name = name;
                emp.salary = salary;
                System.out.println("Employee Updated Successfully!");
                return;
            }
        }
        System.out.println("Employee Not Found!");
    }

    // Delete Employee
    public void deleteEmployee(int id) {
        boolean removed = employees.removeIf(emp -> emp.id == id);

        if (removed) {
            System.out.println("Employee Deleted Successfully!");
        } else {
            System.out.println("Employee Not Found!");
        }
    }
}