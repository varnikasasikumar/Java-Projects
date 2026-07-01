package com.wipro.vehicle.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.wipro.vehicle.bean.*;
import com.wipro.vehicle.service.*;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public String addRecord(HttpServletRequest request) throws Exception{
		String result="";
		VehicleBean vehicleBean=new VehicleBean();
		try {
			Administrator administrator=new Administrator();
			vehicleBean.setCustomerName(request.getParameter("customername"));
			vehicleBean.setVehicleType(request.getParameter("vehicletype"));
			vehicleBean.setRentalDate(Date.valueOf(request.getParameter("rentaldate")));
			vehicleBean.setReturnDate(Date.valueOf(request.getParameter("returndate")));
			vehicleBean.setAmount(Integer.parseInt(request.getParameter("amount")));
			vehicleBean.setRemarks(request.getParameter("remarks"));
			result=administrator.addRecord(vehicleBean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	public VehicleBean viewRecord(String customerName, Date rentalDate) throws Exception{
		VehicleBean vehicleBean=null;
		try {
			Administrator administrator=new Administrator();
			vehicleBean=administrator.viewRecord(customerName, rentalDate);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return vehicleBean;
	}
	
	public List<VehicleBean> viewAllRecords(HttpServletRequest request) throws Exception{
		List<VehicleBean>list=new ArrayList<>();
		Administrator administrator=new Administrator();
		try {
			list=administrator.viewAllRecords();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operations=request.getParameter("operation");
		String result="";
		try {
		if(operations.equals("newRecord")) {
			result = addRecord(request);

			System.out.println("Result = " + result);

			if(result == null || result.isEmpty() || result.equals("INVALID CUSTOMER NAME") || result.equals("INVALID DATE") || result.equals("INVALID RETURN DATE") || result.equals("ALREADY EXISTS")) {
			    response.sendRedirect("error.html");
			} else {
			    response.sendRedirect("success.html");
			}
		}else if(operations.equals("viewRecord")) {
			VehicleBean vehicleBean=viewRecord(request.getParameter("customername"),Date.valueOf(request.getParameter("rentaldate")));
			if(vehicleBean==null) {
				request.setAttribute("msg1","No matching records exists! Please try again!" );
			}else {
				request.setAttribute("record", vehicleBean);
			}
			request.getRequestDispatcher("displayRental.jsp").forward(request, response);
		}else if(operations.equals("viewAllRecords")) {
			List<VehicleBean>list=viewAllRecords(request);
			if(list.isEmpty()) {
				request.setAttribute("msg2","No records Available" );
			}else {
				request.setAttribute("recordList",list);
			}
			request.getRequestDispatcher("displayAllRentals.jsp").forward(request, response);
		}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
