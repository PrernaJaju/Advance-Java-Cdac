<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Book Form</title>

<style>
body {
	font-family: Arial;
	background: #f2f2f2;
}

.container {
	width: 400px;
	background: white;
	margin: 50px auto;
	padding: 30px;
	border: 1px solid #ccc;
}

input {
	width: 100%;
	padding: 10px;
	margin-top: 5px;
	margin-bottom: 15px;
}

button {
	background: blue;
	color: white;
	padding: 10px;
	border: none;
	width: 100%;
}

a {
	text-decoration: none;
}
</style>

</head>
<body>

	<div class="container">

		<h2>Add / Update Book</h2>

		<form:form action="saveBook" modelAttribute="book" method="POST">

			<form:hidden path="id" />

			<label>Book Name</label>
			<form:input path="bookName" />

			<label>Author</label>
			<form:input path="author" />

			<label>Price</label>
			<form:input path="price" />

			<label>Quantity</label>
			<form:input path="quantity" />

			<button type="submit">Save Book</button>

		</form:form>

		<br> <a href="list"> Back to List </a>

	</div>

</body>
</html>