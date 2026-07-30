<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
</head>
<body>
<h1>Update Customer</h1>
<form action="UpdateCustomerServlet">
		<div class="mb-3">
			<label for="cid" class="form-label">Customer Id</label> 
			<input type="number" class="form-control" id="cid" name="cid" aria-describedby="idHelp">
    <div id="idHelp" class="form-text">Enter Customer ID whose details need to be Updated</div>
		</div>
		<div class="mb-3">
			<label for="cname" class="form-label">Customer Name</label> 
			<input type="text" class="form-control" id="cname" name="cname" aria-describedby="nameHelp">
    <div id="nameHelp" class="form-text">Enter Updated Customer Name</div>
		</div>
		<div class="mb-3">
			<label for="city" class="form-label">Customer City</label> 
			<input type="text" class="form-control" id="city" name="city" aria-describedby="cityHelp">
    <div id="cityHelp" class="form-text">Enter Updated Customer City</div>
		</div>
		<button type="submit" class="btn btn-primary">Submit</button>
	</form>
</body>
</html>