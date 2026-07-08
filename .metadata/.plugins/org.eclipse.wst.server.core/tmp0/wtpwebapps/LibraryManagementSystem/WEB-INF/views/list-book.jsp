<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Book List</title>

<style>
body {
	font-family: Arial;
	margin: 30px;
}

h2 {
	text-align: center;
}

table {
	width: 100%;
	border-collapse: collapse;
	margin-top: 20px;
}

th, td {
	border: 1px solid black;
	padding: 10px;
	text-align: center;
}

th {
	background-color: #ddd;
}

a {
	text-decoration: none;
	padding: 8px;
}

.add-btn {
	background: green;
	color: white;
	padding: 10px 15px;
	border-radius: 5px;
}

.edit-btn {
	color: blue;
}

.delete-btn {
	color: red;
}
</style>

</head>
<body>

	<h2>Library Books</h2>

	<a href="showForm" class="add-btn"> Add New Book </a>

	<table>

		<tr>
			<th>ID</th>
			<th>Book Name</th>
			<th>Author</th>
			<th>Price</th>
			<th>Quantity</th>
			<th>Action</th>
		</tr>

		<c:forEach var="tempBook" items="${listBook}">

			<c:url var="updateLink" value="/book/showFormForUpdate">

				<c:param name="bookId" value="${tempBook.id}" />

			</c:url>

			<c:url var="deleteLink" value="/book/delete">

				<c:param name="bookId" value="${tempBook.id}" />

			</c:url>

			<tr>

				<td>${tempBook.id}</td>
				<td>${tempBook.bookName}</td>
				<td>${tempBook.author}</td>
				<td>${tempBook.price}</td>
				<td>${tempBook.quantity}</td>

				<td><a href="${updateLink}" class="edit-btn"> Update </a> | <a
					href="${deleteLink}" class="delete-btn"
					onclick="return confirm('Delete this book?')"> Delete </a></td>

			</tr>

		</c:forEach>

	</table>

</body>
</html>