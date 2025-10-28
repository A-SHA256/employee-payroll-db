package org.example.app;

import org.example.service.EmployeeService;
import org.example.util.ReadInputUtil;

public class App {
    public static void main(String[] args) {
        boolean r = true;

        while(r) {
            System.out.println("1. Add Employee");
            System.out.println("2. Delete Employee");
            System.out.println("3. List All Employees");
            System.out.println("4. Update Salary");
            System.out.println("5. Exit");

            int option = ReadInputUtil.readIntInput("Option: ");

            switch (option) {
                case 1 -> EmployeeService.addEmployee();
                case 2 -> EmployeeService.deleteEmployee();
                case 3 -> EmployeeService.showEmployee();
                case 4 -> EmployeeService.updateSalary();
                case 5 -> r = false;
                default -> System.out.println("Invalid option");
            }
        }
    }
}
