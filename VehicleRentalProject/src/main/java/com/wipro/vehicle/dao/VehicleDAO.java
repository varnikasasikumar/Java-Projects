package com.wipro.vehicle.dao;

import java.sql.*;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.vehicle.util.*;
import com.wipro.vehicle.bean.*;
public class VehicleDAO {

	public String createRecord(VehicleBean vehicleBean) throws Exception{
		System.out.println("Inside createRecord()");
		String recordId="";
		try {
			Connection con=DBUtil.getDBConnection();
			String query="INSERT INTO VEHICLE_RENTAL_TB VALUES(?,?,?,?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1, vehicleBean.getRecordId());
			ps.setString(2, vehicleBean.getCustomerName());
			ps.setString(3, vehicleBean.getVehicleType());
			ps.setDate(4, vehicleBean.getRentalDate());
			ps.setDate(5, vehicleBean.getReturnDate());
			ps.setInt(6, vehicleBean.getAmount());
			ps.setString(7,vehicleBean.getRemarks());
			int rows = ps.executeUpdate();

			if(rows > 0)
			    recordId = vehicleBean.getRecordId();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return recordId;
	}
	
	public VehicleBean fetchRecord(String customerName, Date rentalDate) throws Exception{
		VehicleBean vehicleBean=null;
		
		try {
			Connection con=DBUtil.getDBConnection();
			String query="SELECT * FROM VEHICLE_RENTAL_TB WHERE CUSTOMERNAME=? AND RENTALDATE=?";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1,customerName);
			ps.setDate(2, rentalDate);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				vehicleBean=new VehicleBean();
				vehicleBean.setRecordId(rs.getString(1));
				vehicleBean.setCustomerName(rs.getString(2));
				vehicleBean.setVehicleType(rs.getString(3));
				vehicleBean.setRentalDate(rs.getDate(4));
				vehicleBean.setReturnDate(rs.getDate(5));
				vehicleBean.setAmount(rs.getInt(6));
				vehicleBean.setRemarks(rs.getString(7));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return vehicleBean;
	}
	
	public String generateRecordID(String customerName, Date rentalDate) throws Exception{
		String recordId="";
		int seq_no=0;
		try {
			Connection con=DBUtil.getDBConnection();
			DateFormat format=new SimpleDateFormat("yyyyMMdd");	
			String date=format.format(rentalDate);
			String query="SELECT VEHICLE_RENTAL_SEQ.NEXTVAL FROM DUAL";
			PreparedStatement ps=con.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				seq_no=rs.getInt(1);
			}
			recordId=date+customerName.substring(0,2).toUpperCase()+seq_no;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return recordId;
	}
	
	public boolean recordExists(String customerName, Date rentalDate) throws Exception{
		boolean result=false;
		VehicleBean vehicleBean=null;
		try {
		vehicleBean=fetchRecord(customerName,rentalDate);
		}catch(Exception e) {
			e.printStackTrace();
		}
		if(vehicleBean!=null) {
			result=true;
		}
		return result;
	}
	
	public List<VehicleBean> fetchAllRecords(){
		List<VehicleBean>list=new ArrayList<>();
		VehicleBean vehicleBean=null;
		try {
			Connection con=DBUtil.getDBConnection();
			String query="SELECT * FROM VEHICLE_RENTAL_TB";
			PreparedStatement ps=con.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				 System.out.println("Record Found");
				vehicleBean = new VehicleBean();
				vehicleBean.setRecordId(rs.getString(1));
				vehicleBean.setCustomerName(rs.getString(2));
				vehicleBean.setVehicleType(rs.getString(3));
				vehicleBean.setRentalDate(rs.getDate(4));
				vehicleBean.setReturnDate(rs.getDate(5));
				vehicleBean.setAmount(rs.getInt(6));
				vehicleBean.setRemarks(rs.getString(7));
				list.add(vehicleBean);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	    System.out.println(list.size());

		return list;
	}
}
