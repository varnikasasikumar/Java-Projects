package com.wipro.weather.dao;

import com.wipro.weather.bean.*;
import com.wipro.weather.util.*;
import java.util.*;
import java.sql.*;
import java.sql.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
public class WeatherDAO {

	public String createForecast(WeatherBean weatherBean) throws Exception{
		Connection con=null;
		String result="FAIL";
		try {
			String query="INSERT INTO WEATHER_TB VALUES(?,?,?,?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1,weatherBean.getReportId());
			ps.setString(2,weatherBean.getLocation());
			ps.setDate(3, weatherBean.getDate());
			ps.setInt(4,weatherBean.getTemperature() );
			ps.setInt(5,weatherBean.getHumidity());
			ps.setString(6,weatherBean.getWind());
			ps.setString(7, weatherBean.getForecast());
			int rows=ps.executeUpdate();
			if(rows>0) {
				result=weatherBean.getReportId();
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	public WeatherBean fetchForecast(String location, Date date) throws Exception{
		Connection con=null;
		WeatherBean weatherBean=null;
		try {
			con=DBUtil.getDBConnection();
			String query="SELECT * FROM WEATHER_TB WHERE LOCATION=? AND DATE=? ";
			PreparedStatement ps=con.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			weatherBean=new WeatherBean();
			while(rs.next()) {
				weatherBean.setReportId(rs.getString(1));
				weatherBean.setLocation(rs.getString(2));
				weatherBean.setDate(rs.getDate(3));
				weatherBean.setTemperature(rs.getInt(4));
				weatherBean.setHumidity(rs.getInt(5));
				weatherBean.setWind(rs.getString(6));
				weatherBean.setForecast(rs.getString(7));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return weatherBean;
	}
	public String generateReportID(String location,Date date) throws Exception {
		Connection con=DBUtil.getDBConnection();
		String reportId="";
		int seq_no=0;
		try {
			DateFormat format=new SimpleDateFormat("yyyyMMdd");
			String temp=format.format(date);
			String query="SELECT WEATHER_SEQ.NEXTVAL FROM DUAL";
			PreparedStatement ps=con.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				seq_no=rs.getInt(1);
			}
			reportId=temp+location.substring(0, 2).toUpperCase()+seq_no;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return reportId;
	}
	
	public boolean reportExists(String location,Date date) {
		boolean result=false;
		WeatherBean weatherBean=null;
		try {
			weatherBean=fetchForecast(location,date);
			if(weatherBean!=null) {
				result=true;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return result;
	}

}
