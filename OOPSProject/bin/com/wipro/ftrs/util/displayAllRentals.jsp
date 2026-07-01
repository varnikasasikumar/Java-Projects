<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.wipro.vehicle.bean.VehicleBean" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display ALL Rental</title>
</head>
<body>
<h2>All Rental Details</h2>

<%
List<VehicleBean>list=(List<VehicleBean>) request.getAttribute("recordList");

if(list==null||list.isEmpty()){
	String result=(String) request.getAttribute("msg2");
%>
<h1><%= result %></h1>
<% }else{ 
%>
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
<%for(VehicleBean records:list) {%>
<tr>
<td>
<%= records.getRecordId() %>
</td>
<td>
<%= records.getCustomerName() %>
</td>
<td>
<%= records.getVehicleType() %>
</td>
<td>
<%= records.getRentalDate() %>
</td>
<td>
<%= records.getReturnDate() %>
</td>
<td>
<%= records.getAmount() %>
</td>
<td>
<%= records.getRemarks() %>
</td>
</tr>
<%} %>
</table>
<%} %>
</body>
</html>