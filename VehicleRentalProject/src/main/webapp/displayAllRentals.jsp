<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.wipro.vehicle.bean.VehicleBean" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display All Rentals</title>
</head>
<body>

<h2 align="center">All Rental Records</h2>

<%
List<VehicleBean> list = (List<VehicleBean>)request.getAttribute("recordList");

if(list == null || list.isEmpty()){
%>

<h3 align="center">
<%= request.getAttribute("msg2") %>
</h3>

<%
}
else{
%>

<table border="1" align="center" cellpadding="5">

<tr>
<th>Record ID</th>
<th>Customer Name</th>
<th>Vehicle Type</th>
<th>Rental Date</th>
<th>Return Date</th>
<th>Amount</th>
<th>Remarks</th>
</tr>

<%
for(VehicleBean vehicle : list){
%>

<tr>
<td><%= vehicle.getRecordId() %></td>
<td><%= vehicle.getCustomerName() %></td>
<td><%= vehicle.getVehicleType() %></td>
<td><%= vehicle.getRentalDate() %></td>
<td><%= vehicle.getReturnDate() %></td>
<td><%= vehicle.getAmount() %></td>
<td><%= vehicle.getRemarks() %></td>
</tr>

<%
}
%>

</table>

<%
}
%>

</body>
</html>