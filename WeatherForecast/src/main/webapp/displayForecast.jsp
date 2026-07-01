<%@ page import="com.wipro.weather.bean.WeatherBean" %>

<!DOCTYPE html>
<html>
<head>
<title>Display Forecast</title>
</head>
<body>

<h2>Weather Forecast Details</h2>

<%
WeatherBean weather = (WeatherBean) request.getAttribute("weather");

if (weather == null) {
%>
    <h3>No matching records exists! Please try again!</h3>
<%
} else {
%>
    <table border="1">
        <tr>
            <th>Report ID</th>
            <td><%= weather.getReportId() %></td>
        </tr>
        <tr>
            <th>Location</th>
            <td><%= weather.getLocation() %></td>
        </tr>
        <tr>
            <th>Date</th>
            <td><%= weather.getDate() %></td>
        </tr>
        <tr>
            <th>Temperature</th>
            <td><%= weather.getTemperature() %></td>
        </tr>
        <tr>
            <th>Humidity</th>
            <td><%= weather.getHumidity() %></td>
        </tr>
        <tr>
            <th>Wind</th>
            <td><%= weather.getWind() %></td>
        </tr>
        <tr>
            <th>Forecast</th>
            <td><%= weather.getForecast() %></td>
        </tr>
    </table>
<%
}
%>

<br>
<a href="menu.html">Back to Menu</a>

</body>
</html>