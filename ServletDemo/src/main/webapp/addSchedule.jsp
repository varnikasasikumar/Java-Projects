<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Schedule</title>
</head>
<body>
<form action="MainServlet" method="post">
<h1>Enter Schedule Details</h1><br>
Source:
<input type="text" name="source"><br>
Destination:
<input type="text" name="destination"><br>
Start Time:
<input type="text" name="starttime"><br>
Arrival Time:
<input type="text" name="arrivaltime"><br>
<input type="hidden" name="operation" value="newSchedule">.
<button type="Submit">Create Schedule</button>
</form>
</body>
</html>