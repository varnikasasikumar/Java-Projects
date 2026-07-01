<!DOCTYPE html>
<html>
<head>
<title>Add Forecast</title>
</head>
<body>

<h2>Add Weather Forecast</h2>

<form action="MainServlet" method="post">
    <input type="hidden" name="operation" value="newForecast">

    Location:
    <input type="text" name="location">
    <br><br>

    Date:
    <input type="date" name="date">
    <br><br>

    Temperature:
    <input type="number" name="temperature">
    <br><br>

    Humidity:
    <input type="number" name="humidity">
    <br><br>

    Wind:
    <input type="text" name="wind">
    <br><br>

    Forecast:
    <input type="text" name="forecast">
    <br><br>

    <input type="submit" value="Add Forecast">
</form>

</body>
</html>