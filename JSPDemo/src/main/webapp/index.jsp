<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>JSP DEMO</title>
</head>
<body>
<h2>Time on Server: <%= new Date() %></h2>
<br><br>
Is 65 greater than 57 ? -> <%= (65 > 57) %>

<br><br>
Addition : <%= (10+20) %>
<br><br> 
<%! int cnt=0; %>
<% cnt++; %>
<%= "Vistor Count : "+cnt %>
<br><br>

<form action="table.jsp">
<div>
<label>Enter number: </label>
<input type="number" name="txtNum"> 
</div>
<br>
<div>
<input type="submit" value="Table">
</div>
</form>
</body>
</html>