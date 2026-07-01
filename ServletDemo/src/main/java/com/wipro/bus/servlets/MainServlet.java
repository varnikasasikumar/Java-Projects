package com.wipro.bus.servlets;
import com.wipro.bus.service.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import com.wipro.bus.bean.*;
import java.util.*;
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation = request.getParameter("operation");
        if ("newSchedule".equals(operation)) {
            String result = addSchedule(request);
            if(result.equals("SUCCESS")) {
            	response.sendRedirect("success.jsp");
            }else {
            	response.sendRedirect("errorInserting.html");
            }
        }else if("viewSchedule".equals(operation)){
        	ArrayList<ScheduleBean>list=new ArrayList<>();
        	list=viewSchedule(request);
        	if(list==null||list.isEmpty()) {
        		request.setAttribute("message","No matching schedules exists!Please try again!");
        	}else {
        		request.setAttribute("list", list);
        	}
        	
        	RequestDispatcher rd=request.getRequestDispatcher("displaySchedule.jsp");
        	rd.forward(request, response);
        	
        }
	}
	
	public String addSchedule(HttpServletRequest request) {
		String result="";
		try {
			ScheduleBean sb=new ScheduleBean();
			sb.setSource(request.getParameter("source"));
			sb.setDestination(request.getParameter("destination"));
			sb.setStartTime(request.getParameter("starttime"));
			sb.setArrivalTime(request.getParameter("arrivaltime"));
			Administrator ad=new Administrator();
			result=ad.addSchedule(sb);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	public ArrayList<ScheduleBean>viewSchedule(HttpServletRequest request){
		ArrayList<ScheduleBean>list=new ArrayList<>();
		try {
			Administrator a=new Administrator();
			list=a.viewSchedule(request.getParameter("source"),request.getParameter("destination"));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}
