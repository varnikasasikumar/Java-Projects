<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Rental Record</title>
</head>
<body>

<h2>View Rental Record</h2>

<form action="MainServlet" method="post">

    <input type="hidden" name="operation" value="viewRecord">

    <table>
        <tr>
            <td>Customer Name:</td>
            <td>
                <input type="text" name="customername" required>
            </td>
        </tr>

        <tr>
            <td>Rental Date:</td>
            <td>
                <input type="date" name="rentaldate" required>
            </td>
        </tr>

        <tr>
            <td colspan="2">
                <input type="submit" value="View Record">
            </td>
        </tr>
    </table>

</form>

</body>
</html>