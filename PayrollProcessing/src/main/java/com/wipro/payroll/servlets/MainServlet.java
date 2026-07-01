package com.wipro.payroll.servlets;

import java.io.IOException;

import com.wipro.payroll.bean.PayslipBean;
import com.wipro.payroll.service.Administrator;
import com.wipro.payroll.util.InvalidInputException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public String generatePayslip(HttpServletRequest request) throws InvalidInputException{
		Administrator administrator = new Administrator();
		PayslipBean payslipBean=new PayslipBean();
		payslipBean.setEmpId(request.getParameter("empId"));
		payslipBean.setMonth(request.getParameter("month"));
		payslipBean.setYear(request.getParameter("year"));
		payslipBean.setBasic(Double.valueOf(request.getParameter("basic")));
		payslipBean.setCommutation(Double.valueOf(request.getParameter("commutation")));
		payslipBean.setHrAllowance(Double.valueOf(request.getParameter("hrAllowance")));
		String result=administrator.addPayslip(payslipBean);
		return result;
	}
	
	public PayslipBean viewPayslip(HttpServletRequest request) {
		Administrator administrator = new Administrator();
		PayslipBean payslipBean=new PayslipBean();
		payslipBean=administrator.viewPayslip(request.getParameter("empId"));
		return payslipBean;
	}
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		String operation=request.getParameter("operation");
		if(operation.equals("generate")) {
			String result="FAIL";
			try {
				result = generatePayslip(request);
				
			} catch (InvalidInputException e) {
				e.printStackTrace();
			}
			if(result.equals("SUCCESS")) {
				response.sendRedirect("success.html");
			}else {
				response.sendRedirect("error.html");
			}
		}else if(operation.equals("view")) {
			PayslipBean payslipBean=new PayslipBean();
			payslipBean=viewPayslip(request);
			if(payslipBean==null) {
				request.setAttribute("error", "No matching records exists! Please try again!");
			}else {
				request.setAttribute("view",payslipBean);
			}
			request.getRequestDispatcher("displayPayslip.jsp").forward(request, response);
		}
	}

}
