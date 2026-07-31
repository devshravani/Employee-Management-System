package com.ems.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.ems.model.Employee;
import com.ems.util.DBConnection;

public class EmployeeDAO {

    	public boolean addEmployee(Employee emp) {

    	    boolean status = false;

    	    try {

    	        Connection con = DBConnection.getConnection();

    	        System.out.println("Connection = " + con);

    	        String sql =
    	            "INSERT INTO employee(emp_name,email,department,salary) VALUES(?,?,?,?)";

    	        PreparedStatement ps = con.prepareStatement(sql);

    	        ps.setString(1, emp.getEmpName());
    	        ps.setString(2, emp.getEmail());
    	        ps.setString(3, emp.getDepartment());
    	        ps.setDouble(4, emp.getSalary());

    	        int rows = ps.executeUpdate();

    	        System.out.println("Rows Inserted = " + rows);

    	        if (rows > 0) {
    	            status = true;
    	        }

    	        con.close();

    	    } catch (Exception e) {
    	        e.printStackTrace();
    	    }

    	    return status;
    	}
    public List<Employee> getAllEmployees() {

        List<Employee> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM employee";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Employee emp = new Employee();

                emp.setEmpId(rs.getInt("emp_id"));
                emp.setEmpName(rs.getString("emp_name"));
                emp.setEmail(rs.getString("email"));
                emp.setDepartment(rs.getString("department"));
                emp.setSalary(rs.getDouble("salary"));

                list.add(emp);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}