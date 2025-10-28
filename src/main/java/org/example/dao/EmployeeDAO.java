package org.example.dao;

import org.example.model.Employee;
import org.example.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
    private Connection conn;

    public void createConnection() {
        try{
            if (conn == null || conn.isClosed()) {
                conn = DBUtil.getConnection();
            }
        } catch (SQLException ex) {
            System.out.println("Error creating connection");
        }
    }
    public void addEmployee(Employee e) {
        String q = "INSERT INTO employees(name, position, salary) VALUES(?, ?, ?);";
        createConnection();
        try(PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setString(1, e.getName());
            ps.setString(2, e.getPosition());
            ps.setDouble(3, e.getSalary());
            ps.executeUpdate();
            System.out.println("Employee added");
        } catch (SQLException ex) {
            System.out.println("Error adding employee: " + ex.getMessage());
        }
    }

    public void deleteEmployee(int id) {
        String q = "DELETE FROM employees WHERE id = ?;";
        createConnection();
        try(PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Employee deleted");
        } catch (SQLException ex) {
            System.out.println("Error deleting employee: " + ex.getMessage());
        }
    }
    public void updateSalary(int id, double newSalary) {
        String q = "UPDATE employees SET salary = ? WHERE id = ?;";
        try{
            createConnection();
            try(PreparedStatement ps = conn.prepareStatement(q)) {
                conn.setAutoCommit(false);
                ps.setDouble(1, newSalary);
                ps.setInt(2, id);
                ps.executeUpdate();
                conn.commit();
                System.out.println("Salary updated");
            } catch (SQLException ex) {
                try{
                    if (conn != null && !conn.isClosed()) {
                        conn.rollback();
                    }
                } catch (SQLException ex1) {
                    System.out.println("Error while rollback: " + ex1.getMessage());
                }
                System.out.println("Error deleting employee: " + ex.getMessage());
            } finally {
                if (conn != null && !conn.isClosed()) {
                    conn.setAutoCommit(true);
                }
            }
        } catch (SQLException ex1) {
            System.out.println("Error connecting to DB: " + ex1.getMessage());
        }
    }

    public List<Employee> showEmployees() {
        List<Employee> emList = new ArrayList<>();
        String q = "SELECT * FROM employees;";
        createConnection();
        try(Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(q);
            while(rs.next()) {
                emList.add(new Employee(rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getDouble(4)));
            }
            return emList;
        } catch (SQLException ex) {
            System.out.println("Error showing employees: " + ex.getMessage());
        }
        return emList;
    }

}
