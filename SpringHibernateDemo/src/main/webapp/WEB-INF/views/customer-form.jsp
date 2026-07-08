<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>

<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Customer Form</title>
</head>
<body>

<h2>Spring MVC CRUD Operation</h2>
<h3>Customer Form</h3>
<hr>

<form:form action="saveCustomer" method="post" modelAttribute="customer">

    <form:hidden path="id"/>

    <table>
        <tr>
            <td>Enter First Name:</td>
            <td><form:input path="firstName"/></td>
        </tr>

        <tr>
            <td>Enter Last Name:</td>
            <td><form:input path="lastName"/></td>
        </tr>

        <tr>
            <td>Enter Email-id:</td>
            <td><form:input path="email"/></td>
        </tr>

        <tr>
            <td></td>
            <td><input type="submit" value="Submit"></td>
        </tr>
    </table>

</form:form>

</body>
</html>