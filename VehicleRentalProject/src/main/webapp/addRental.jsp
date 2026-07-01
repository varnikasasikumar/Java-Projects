<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Rental</title>
</head>
<body>
<form action="MainServlet" method="post">
<input type="hidden" name="operation" value="newRecord"> 
<table border="0">
<tr>
<td>CUSTOMERNAME:</td>
<td>
<input type="text" name="customername">
</td>
</tr>
<tr>
<td>VEHICLETYPE:</td>
<td>
<input type="text" name="vehicletype">
</td>
</tr>
<tr>
<td>RENTALDATE:</td>
<td>
<input type="date" name="rentaldate">
</td>
</tr>
<tr>
<td>RETURNDATE:</td>
<td>
<input type="date" name="returndate">
</td>
</tr>
<tr>
<td>AMOUNT:</td>
<td>
<input type="number" name="amount">
</td>
</tr>
<tr>
<td>REMARKS:</td>
<td>
<input type="text" name="remarks">
</td>
</tr>
</table>
<br>
<button type="submit">Add Rental</button>
</form>
</body>
</html>