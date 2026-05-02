<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Add Employee</title>
    <style>
        body {
            font-family: Arial;
            background-color: #f4f6f8;
            padding: 20px;
        }

        h2 {
            color: #333;
        }

        form {
            background: white;
            padding: 20px;
            width: 320px;
            border-radius: 8px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }

        label {
            margin-top: 10px;
            display: block;
            font-weight: bold;
        }

        input, select {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
        }

        button {
            margin-top: 15px;
            padding: 10px;
            background-color: #4CAF50;
            color: white;
            border: none;
            width: 100%;
            border-radius: 5px;
        }

        a {
            display: inline-block;
            margin-top: 15px;
            text-decoration: none;
            color: #4CAF50;
        }
    </style>
</head>

<body>

<h2>Add Employee</h2>

<form action="/employees" method="post">

    <label>Name:</label>
    <input type="text" name="name" required/>

    <label>Email:</label>
    <input type="text" name="email" required/>

    <label>Salary:</label>
    <input type="number" name="salary" required/>

    <label>Department:</label>
    <select name="department.id" required>
        <c:forEach var="dept" items="${departments}">
            <option value="${dept.id}">${dept.name}</option>
        </c:forEach>
    </select>

    <button type="submit">Save</button>

</form>

<a href="/employees">← Back to Employees</a>

</body>
</html>