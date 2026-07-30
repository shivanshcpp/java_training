<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
	crossorigin="anonymous">
</head>
<body>
	<h1>Delete Customer</h1>
	<form action="DeleteCustomerServlet">
		<div class="mb-3">
			<label for="cid" class="form-label">Customer Id</label> <input
				type="number" class="form-control" id="cid" name="cid"
				aria-describedby="idHelp">
			<div id="idHelp" class="form-text">Enter Customer ID whose
				details need to be Deleted</div>
<!--		</div>
		<h3>Are you sure you want to delete?</h3>
		<div class="form-check">
			<input class="form-check-input" type="radio" name="yes" id="yes">
			<label class="form-check-label" for="yes"> Yes </label>
		</div>
		<div class="form-check">
			<input class="form-check-input" type="radio" name="no" id="no">
			<label class="form-check-label" for="no"> No </label>
		</div> 
-->
		<button type="submit" class="btn btn-primary">Submit</button>
	</form>

</body>
</html>