<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>User Registration</h2>
<form action="register" method="post">
	<div>
		<label>UserName:</label><br>
		<input type="text" name="username" required>
	</div>
	<br>
	<div>
		<label>Password:</label><br>
		<input type="password" name="password" required>
	</div>
	<br>
	<div>
		<label>Mobile Number:</label><br>
		<input type="text" name="mobile" required>
	</div>
	<br>
	<div>
		<label>Email ID:</label><br>
		<input type="email" name="email" required>
	</div>
	<br>
	
	<button type="submit">Submit</button>

</form>


</body>
</html>