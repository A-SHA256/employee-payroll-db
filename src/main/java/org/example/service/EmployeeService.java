package org.example.service;

import org.example.dao.EmployeeDAO;
import org.example.model.Employee;
import org.example.util.ReadInputUtil;

import java.util.List;

public class EmployeeService {

    private static final EmployeeDAO dao = new EmployeeDAO();

    public static void addEmployee() {
        String name = ReadInputUtil.readStringInput("Name: ");
        String position = ReadInputUtil.readStringInput("Position: ");
        double salary = ReadInputUtil.readDoubleInput("Salary: ");
        dao.addEmployee(new Employee(name, position, salary));
    }

    public static void deleteEmployee() {
        int id = ReadInputUtil.readIntInput("ID: ");
        dao.deleteEmployee(id);
    }

    public static void updateSalary() {
        int id = ReadInputUtil.readIntInput("ID: ");
        double newSalary = ReadInputUtil.readDoubleInput("New Salary: ");
        dao.updateSalary(id, newSalary);
    }

    public static void showEmployee() {
        List<Employee> emList = dao.showEmployees();
        if(emList.isEmpty()) {
            System.out.println("No employees in the list");
            return;
        }
        for (Employee e : emList) {
            System.out.printf("%nID: %d%nName: %s%nPosition: %s%nSalary: %.2f%n%n",
                    e.getId(),
                    e.getName(),
                    e.getPosition(),
                    e.getSalary());
        }
    }
}
