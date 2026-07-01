<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Payslip Generate Page</title>
</head>
<body>
<h1>Employee Details:</h1>
<form action="MainServlet" method="post">
<input type="hidden" name="operation" value="generate">
<table border="0">
<tr>
<td>Employee Id:</td>
<td><input type="text" name="empId"></td>
</tr>
<tr>
<td>Month:</td>
<td><input type="text" name="month"></td>
</tr>
<tr>
<td>Year:</td>
<td><input type="text" name="year"></td>
</tr>
<tr>
<td>Basic Salary:</td>
<td><input type="number" name="basic"></td>
</tr>
<tr>
<td>Commutation:</td>
<td><input type="number" name="commutation"></td>
</tr>
<tr>
<td>HR Allowance:</td>
<td><input type="number" name="hrAllowance"></td>
</tr>
</table>
<button type="submit">Generate Payslip</button>
</form>
</body>
</html>