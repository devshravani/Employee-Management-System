<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Employee</title>

<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="container">

    <div class="card">

        <h2>Add Employee</h2>

        <form action="addEmployee" method="post">

            Name

            <input type="text"
                   name="name"
                   required>

            Email

            <input type="email"
                   name="email"
                   required>

            Department

            <input type="text"
                   name="department"
                   required>

            Salary

            <input type="number"
                   name="salary"
                   required>

            <input type="submit"
                   value="Save Employee"
                   class="btn">

        </form>

        <br>

        <a href="index.jsp">
            Back Home
        </a>

    </div>

</div>

</body>
</html>