package com.ems.servlet;

import java.io.IOException;
import java.util.List;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/viewEmployee")
public class ViewEmployeeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        EmployeeDAO dao = new EmployeeDAO();

        List<Employee> list =
                dao.getAllEmployees();

        request.setAttribute(
                "employeeList",
                list);

        request.getRequestDispatcher(
                "viewEmployees.jsp")
                .forward(request, response);
    }
}