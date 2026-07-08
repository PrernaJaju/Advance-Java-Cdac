<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Library Management System</title>

<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f2f2f2;
	text-align: center;
	margin-top: 100px;
}

.container {
	background-color: white;
	width: 450px;
	margin: auto;
	padding: 30px;
	border: 1px solid lightgray;
}

h1 {
	color: #333;
}

p {
	color: #666;
	font-size: 18px;
}

.btn {
	text-decoration: none;
	background-color: blue;
	color: white;
	padding: 10px 20px;
	border-radius: 5px;
}

.btn:hover {
	background-color: darkblue;
}
</style>

</head>
<body>

	<div class="container">

		<h1>Library Management System</h1>

		<p>Manage your books easily</p>

		<br> <a href="book/list" class="btn"> Enter Book </a>

	</div>

</body>
</html>