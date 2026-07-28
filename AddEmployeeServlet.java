package com.ems.servlet;

import java.io.IOException;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addEmployee")
public class AddEmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("=== AddEmployeeServlet Called ===");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String department = request.getParameter("department");

        String salaryStr = request.getParameter("salary");

        System.out.println("Name = " + name);
        System.out.println("Email = " + email);
        System.out.println("Department = " + department);
        System.out.println("Salary = " + salaryStr);

        double salary = Double.parseDouble(salaryStr);

        Employee emp = new Employee();

        emp.setEmpName(name);
        emp.setEmail(email);
        emp.setDepartment(department);
        emp.setSalary(salary);

        EmployeeDAO dao = new EmployeeDAO();

        boolean status = dao.addEmployee(emp);

        System.out.println("Insert Status = " + status);

        response.sendRedirect("viewEmployee");
    }
}