<%@ page import="java.util.List" %>
<%@ page import="com.ems.model.Employee" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Employees</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="container">

    <div class="card">

        <h2>Employee List</h2>

        <table>

            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Department</th>
                <th>Salary</th>
            </tr>

<%
@SuppressWarnings("unchecked")
List<Employee> list = (List<Employee>) request.getAttribute("employeeList");

if(list != null)
{
    for(Employee emp : list)
    {
%>
            <tr>

                <td><%= emp.getEmpId() %></td>

                <td><%= emp.getEmpName() %></td>

                <td><%= emp.getEmail() %></td>

                <td><%= emp.getDepartment() %></td>

                <td><%= emp.getSalary() %></td>

            </tr>

<%
    }
}
%>

        </table>

        <br>

        <div class="menu">

            <a href="addEmployee.jsp">
                Add Employee
            </a>

            <a href="index.jsp">
                Home
            </a>

        </div>

    </div>

</div>

</body>
</html>