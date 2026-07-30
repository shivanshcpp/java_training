<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link action="create" href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Account Form</h1>
	<form method="post">
		<div class="mb-3">
			<label class="form-label">Account Number</label> <input type="number"
				name="accNo" class="form-control" required>
		</div>
		 
		<div class="mb-3">
			<label class="form-label">Account Holder Name</label> <input
				type="text" name="accHolderName" class="form-control" required>
		</div>
		 
		<div class="mb-3">
			<label class="form-label">Bank Name</label> <input type="text"
				name="bankName" class="form-control" required>
		</div>
		 
		<div class="mb-3">
			<label class="form-label">Address</label>
			<textarea name="address" class="form-control" rows="3" required></textarea>
		</div>
		 
		<div class="mb-3">
			<label class="form-label">Balance</label> <input type="number"
				step="0.01" name="balance" class="form-control" required>
		</div>
		 
		<div class="text-center">
			<button type="submit" class="btn btn-success">Add Account</button>
			 
			<button type="reset" class="btn btn-secondary">Reset</button>
		</div>
		 
	</form>
</body>
</html>

