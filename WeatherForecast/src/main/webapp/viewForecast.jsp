<!DOCTYPE html>
<html>
<head>
<title>View Forecast</title>
</head>
<body>

<h2>View Weather Forecast</h2>

<form action="MainServlet" method="post">
    <input type="hidden" name="operation" value="viewForecast">

    Location:
    <input type="text" name="location">
    <br><br>

    Date:
    <input type="date" name="date">
    <br><br>

    <input type="submit" value="Search">
</form>

</body>
</html>