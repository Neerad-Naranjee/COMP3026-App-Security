<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<div align="center">
		<h1>Registration Form</h1>

		<!-- form action ="StudentServlet" method="post"> -->
		<form action="<%=request.getContextPath()%>/RegisterServlet"
			method="post">
			<table style="width: 80%">
				<tr>
					<td>UserID</td>
					<td><input type="text" name="UserID" required /></td>
				</tr>
				<tr>
					<td>Password</td>
					<td><input type="password" name="Password" required /></td>
				</tr>
				<tr>
					<td>Name</td>
					<td><input type="text" name="Name" required /></td>
				</tr>
				<tr>
					<td>Address</td>
					<td><input type="text" name="Address" /></td>
				</tr>
				<tr>
					<td>Country</td>
					<td><select name="Country" required>
							<option value="">--Choose Country--</option>
							<option value="Canada">Canada</option>
							<option value="USA">USA</option>
							<option value="UK">UK</option>
					</select></td>
				</tr>
				<tr>
					<td>ZIP Code</td>
					<td><input type="text" name="Zip" required /></td>
				</tr>
				<tr>
					<td>Email</td>
					<td><input type="email" name="Email" required /></td>
				</tr>
				<tr>
					<td>Sex</td>
					<td><input type="radio" name="Sex" value="Male" required />Male
						<input type="radio" name="Sex" value="Female" required />Female</td>
				</tr>
				<tr>
					<td>Language</td>
					<td><input type="checkbox" name="Language" value="English"
						required /> English <input type="checkbox" name="Language"
						value="Non-English" required /> Non-English</td>
				</tr>
				<tr>
					<td>About</td>
					<td><textarea name="About" rows="4" cols="30"></textarea></td>
				</tr>

			</table>
			<input type="submit" value="Submit" />
		</form>
	</div>

</body>
</html>