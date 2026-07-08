<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Registration</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body>

<div class="container mt-5">

<div class="card p-3 mx-auto" style="width:350px;">

<h3 class="text-center">Student Registration</h3>

<form action="register" method="post">

<label>Name</label>
<input type="text" name="name" class="form-control" required>

<label class="mt-2">Email</label>
<input type="email" name="email" class="form-control" required>

<label class="mt-2">Password</label>
<input type="password" name="password" class="form-control" required>

<label class="mt-2">Mobile</label>
<input type="text" name="mobile" class="form-control" required>

<button type="submit" class="btn btn-success w-100 mt-3">
Register
</button>

</form>

<a href="index.jsp" class="btn btn-secondary w-100 mt-2">
Back
</a>

</div>

</div>

</body>
</html>