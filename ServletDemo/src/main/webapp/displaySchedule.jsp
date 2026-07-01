<%@ page import="java.util.ArrayList" %>
<%@ page import="com.wipro.bus.bean.ScheduleBean" %>

<html>
<head>
<title>Display Schedule</title>
</head>
<body>
<%
String msg = (String) request.getAttribute("message");
if(msg != null){
%>
<h3><%= msg %></h3>
<%
}else{
ArrayList<ScheduleBean> list =
    (ArrayList<ScheduleBean>) request.getAttribute("list");
if(list != null){
%>
<table border="1">
<tr>
    <th>Schedule ID</th>
    <th>Source</th>
    <th>Destination</th>
    <th>Start Time</th>
    <th>Arrival Time</th>
</tr>
<%
for(ScheduleBean sb : list){
%>
<tr>
    <td><%= sb.getScheduleId() %></td>
    <td><%= sb.getSource() %></td>
    <td><%= sb.getDestination() %></td>
    <td><%= sb.getStartTime() %></td>
    <td><%= sb.getArrivalTime() %></td>
</tr>
<%
}
%>
</table>
<%
}
}
%>
</body>
</html>