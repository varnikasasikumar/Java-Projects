<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.wipro.vehicle.bean.VehicleBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Rental</title>
</head>
<body>
<h2>Rental Details</h2>

<%
VehicleBean vehicle=(VehicleBean) request.getAttribute("record");

if(vehicle==null){
	String result=(String) request.getAttribute("msg1");
%>
<h1><%= result %></h1>
<% }else{ %>
<table border="">
<tr>
<th>RECORDID:</th>
<th>CUSTOMERNAME:</th>
<th>VEHICLETYPE:</th>
<th>RENTALDATE:</th>
<th>RETURNDATE:</th>
<th>AMOUNT:</th>
<th>REMARKS:</th>
</tr>
<tr>
<td>
<%= vehicle.getRecordId() %>
</td>
<td>
<%= vehicle.getCustomerName() %>
</td>
<td>
<%= vehicle.getVehicleType() %>
</td>
<td>
<%= vehicle.getRentalDate() %>
</td>
<td>
<%= vehicle.getReturnDate() %>
</td>
<td>
<%= vehicle.getAmount() %>
</td>
<td>
<%= vehicle.getRemarks() %>
</td>
</tr>
</table>
<%} %>
</body>
</html>