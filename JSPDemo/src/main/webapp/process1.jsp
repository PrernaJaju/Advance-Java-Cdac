<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1" errorPage="error.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%
	int no1= Integer.parseInt(request.getParameter("txtNum1"));
int no2= Integer.parseInt(request.getParameter("txtNum2"));
int result = no1/no2;
out.write("result:"+result);

%>
</body>
</html>