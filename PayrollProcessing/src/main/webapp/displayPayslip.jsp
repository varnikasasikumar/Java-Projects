<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.wipro.payroll.bean.PayslipBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Slip Display Page</title>
</head>
<body>
<h1>Payroll Slip</h1>
<%
PayslipBean payslip=(PayslipBean) request.getAttribute("view");
if(payslip==null){
%>
<h1>
<%= request.getAttribute("error") %>
</h1>
<%}else{ %>
<table border="0">
<tr>
<td>Employee Id:</td>
<td><%= payslip.getEmpId()%></td>
</tr>
<tr>
<td>Month:</td>
<td><%= payslip.getMonth()%></td>
</tr>
<tr>
<td>Year:</td>
<td><%= payslip.getYear()%></td>
</tr>
<tr>
<td>Basic Salary:</td>
<td><%= payslip.getBasic()%></td>
</tr>
<tr>
<td>Commutation:</td>
<td><%= payslip.getCommutation()%></td>
</tr>
<tr>
<td>HR Allowance:</td>
<td><%= payslip.getHrAllowance()%></td>
</tr>
<tr>
<td>Privident Fund:</td>
<td><%= payslip.getProvidentFund()%></td>
</tr>
<tr>
<td>Total Salary:</td>
<td><%= payslip.getTotalSalary()%></td>
</tr>
<tr>
<td>Income Tax:</td>
<td><%= payslip.getIncomeTax()%></td>
</tr>
<tr>
<td>Payable Amount:</td>
<td><%= payslip.getPayableAmount()%></td>
</tr>
</table>
<%} %>
</body>
</html>