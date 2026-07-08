<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" import="com.app.model.Student"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student Result</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="css/style.css">
</head>
<body>
<% 
Student s=(Student)session.getAttribute("student"); 
if(s==null){
	response.sendRedirect("studLogin.html"); 
	return; }
%>
<div class="main-container">
<div class="left-panel result-panel">
<h2>Student Result</h2>
<p>Academic Performance Report</p>
<table class="table table-bordered text-center result-table">
<thead>
<tr>
<th>PRN</th>
<th>Name</th>
<th>C++</th>
<th>Java</th>
<th>DBT</th>
<th>WPT</th>
<th>ADS</th>
<th>Total</th>
<th>%</th>
<th>Result</th>
</tr>
</thead>
<tbody>
<tr>
<td><%= s.getPrn() %></td>
<td><%= s.getName() %></td>
<td><%= s.getSub1() %></td>
<td><%= s.getSub2() %></td>
<td><%= s.getSub3() %></td>
<td><%= s.getSub4() %></td>
<td><%= s.getSub5() %></td>
<td><%= s.getTotal() %></td>
<td><%= s.getPercent() %>%</td>
<td><% if(s.getResult().equals("Pass"))
{ %>
<span class="badge bg-success p-2">PASS</span>

<% } else { %>

<span class="badge bg-danger p-2">FAIL</span>
<% } %>
</td>
</tr>
</tbody>
</table>
<a href="studLogin.html" class="btn btn-custom mt-3">Back</a>
</div>
<div class="right-panel">
<h1>Student
<br> Result</h1>

<p>View student marks, percentage and result details.</p>
<img src="images/img1.png" class="portal-image">
</div>
</div>
</body>
</html>