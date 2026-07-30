<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert Title here</title>
</head>
<body>
	<h1> Login Form</h1>
	<form action="LoginServlet">
	<label>UserName:</label>
		<input type="text" name="uname">
		<br>
		<label>Password:</label>
			<input type="text" name="pwd"><br>
			<button>Submit</button>
	</form>
</body>
</html>