package com.wipro.weather.service;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.util.*;
import com.wipro.weather.dao.*;
import java.sql.Date;
import java.time.LocalDate;
public class Administrator {

	public String addForecast(WeatherBean weatherBean) throws InvalidInputException{
		WeatherDAO weatherDao=new WeatherDAO();
		String reportId="";
		String result="";
		try {
		LocalDate weatherDate = weatherBean.getDate().toLocalDate();	
		boolean res=weatherDao.reportExists(weatherBean.getLocation(),weatherBean.getDate());
		if(weatherBean!=null&&weatherBean.getLocation()!=null&&weatherBean.getDate()!=null&&weatherBean.getLocation().length()>2&&weatherDate.isAfter(LocalDate.now())&&!res) {
		reportId=weatherDao.generateReportID(weatherBean.getLocation(),weatherBean.getDate());
		weatherBean.setReportId(reportId);
		result=weatherDao.createForecast(weatherBean);
		}
		else if(weatherBean.getLocation().length()<2) {
			return "INVALID LOCATION";
		}
		else if(!weatherDate.isAfter(LocalDate.now())) {
			return "INVALID DATE";
		}
		else if(res) {
			return "ALREADY EXIST";
		}
		else {
			throw new InvalidInputException();
		}
	}catch(Exception e) {
		e.printStackTrace();
	}
		return result;
	}
	
	public WeatherBean viewForecast(String location,Date date) {
		WeatherBean weatherBean=null;
		WeatherDAO weatherDao=new WeatherDAO();
		try {
			weatherBean=weatherDao.fetchForecast(location, date);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return weatherBean;
	}
}
