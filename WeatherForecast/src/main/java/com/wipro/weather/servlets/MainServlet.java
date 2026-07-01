package com.wipro.weather.servlets;

import jakarta.servlet.ServletException;
import com.wipro.weather.service.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import oracle.sql.DATE;

import java.io.IOException;
import java.time.LocalDate;
import java.sql.Date;

import com.wipro.weather.bean.*;
import java.time.LocalDate;
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	public String addForecast(HttpServletRequest request) {
		String result="";
		WeatherBean weatherBean=new WeatherBean();
		try {
			Administrator administrator=new Administrator();
			weatherBean.setLocation(request.getParameter("location"));
			weatherBean.setDate(Date.valueOf(request.getParameter("date")));
			weatherBean.setHumidity(Integer.parseInt(request.getParameter("humidity")));
			weatherBean.setTemperature(Integer.parseInt(request.getParameter("temperature")));
			weatherBean.setWind(request.getParameter("wind"));
			weatherBean.setForecast(request.getParameter("forecast"));
			result=administrator.addForecast(weatherBean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	public WeatherBean viewForecast(HttpServletRequest request) {
		WeatherBean weatherBean=null;
		Administrator administrator=new Administrator();
		try {
			weatherBean=administrator.viewForecast(request.getParameter("location"),Date.valueOf(request.getParameter("date")));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return weatherBean;
	}
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operations=request.getParameter("operations");
		String result="";
		if(operations.equals("newForecast")) {
			result=addForecast(request);
			if(result.equals("FAIL")) {
				response.sendRedirect("error.html");
			}else {
				response.sendRedirect("success.html");
			}
		}else if(operations.equals("viewForecast")) {
			WeatherBean weatherBean=null;
			weatherBean=viewForecast(request);
			if(weatherBean==null) {
				request.setAttribute("message","No matching records exists! Please try again");
			}else {
				request.setAttribute("weatherBean", weatherBean);
			}
			request.getRequestDispatcher("displayForecast.jsp").forward(request, response);
		}
	}

}
