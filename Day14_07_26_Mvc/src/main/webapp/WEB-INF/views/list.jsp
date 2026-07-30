<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
    
<!DOCTYPE html>
<html>
<head>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Accounts List</h1>
<a href="accounts/add" class="btn btn-primary">Add</a>
<table class="table table-striped">

<tr>
	<th>AccountId</th>
	<th>AccountHolderName</th>
	<th>BankName</th>
	<th>Action</th>
</tr>
<c:forEach items="${accountsList}" var="acc">
	<tr>
		<td>${acc.accNo}</td>
		<td>${acc.accHolderName}</td>
		<td>${acc.balance}</td>
		<td>
			<button href="accounts/update/${acc.accNo}" class="btn btn-primary">Update</button>
			<button class="btn btn-danger">Delete</button>
			<button href="accounts/info/${acc.accNo}"class="btn btn-info">Info</button>
		</td>
	</tr>
</c:forEach>

</table>

</body>
</html>