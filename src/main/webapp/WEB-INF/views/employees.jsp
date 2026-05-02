<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Employees</title>
    <style>
        body {
            font-family: Arial;
            background-color: #f4f6f8;
            padding: 20px;
        }

        h2 {
            color: #333;
        }

        .top-bar {
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        a {
            padding: 8px 12px;
            background-color: #4CAF50;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }

        table {
            margin-top: 20px;
            width: 90%;
            border-collapse: collapse;
            background: white;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }

        th, td {
            padding: 10px;
            border: 1px solid #ddd;
            text-align: center;
        }

        th {
            background-color: #4CAF50;
            color: white;
        }

        tr:hover {
            background-color: #f1f1f1;
        }

        .empty {
            margin-top: 20px;
            color: gray;
        }
    </style>
</head>

<body>

<div class="top-bar">
    <h2>Employees List</h2>
    <a href="/employees/new">+ Add Employee</a>
</div>

<c:choose>

    <c:when test="${empty employees}">
        <p class="empty">No employees found. Add one!</p>
    </c:when>

    <c:otherwise>
        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Salary</th>
                <th>Department</th>
            </tr>

            <c:forEach var="emp" items="${employees}">
                <tr>
                    <td>${emp.id}</td>
                    <td>${emp.name}</td>
                    <td>${emp.email}</td>
                    <td>${emp.salary}</td>
                    <td>
                        <c:choose>
                            <c:when test="${emp.department != null}">
                                ${emp.department.name}
                            </c:when>
                            <c:otherwise>
                                Not Assigned
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>

        </table>
    </c:otherwise>

</c:choose>

</body>
</html>