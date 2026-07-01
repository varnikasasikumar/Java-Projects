package com.wipro.payroll.service;

import java.time.LocalDate;

import com.wipro.payroll.bean.PayslipBean;
import com.wipro.payroll.dao.PayslipDAO;
import com.wipro.payroll.util.InvalidInputException;

public class Administrator {
	
	public String addPayslip(PayslipBean payslipBean) throws InvalidInputException{
		String result="FAIL";
		PayslipDAO payslipDAO=new PayslipDAO();
		if(payslipBean!=null && payslipBean.getEmpId()!=null&& payslipBean.getMonth()!=null&& payslipBean.getYear()!=null&& payslipBean.getBasic()>0&&payslipBean.getCommutation()>0&& payslipBean.getHrAllowance()>0){
			if(!payslipBean.getMonth().equalsIgnoreCase(String.valueOf(LocalDate.now().getMonth().name()))||!payslipBean.getYear().equalsIgnoreCase(String.valueOf(LocalDate.now().getYear()))) {
				throw new InvalidInputException("Invalid Date/Month");
				}
			if(payslipDAO.payslipExists(payslipBean.getEmpId())) {
				throw new InvalidInputException("Payslip Already Exists");
			}
			double basicSalary=payslipBean.getBasic();
			double Commutation=payslipBean.getCommutation();
			double HrAllowance=payslipBean.getHrAllowance();
			double providentFund=(basicSalary*(0.12));
			double incomeTax =0;
			if(basicSalary>84000) {
				incomeTax=(basicSalary*(0.30));
			}else if(basicSalary>=42001&&basicSalary<=84000) {
				incomeTax=(basicSalary*(0.20));
			}else if(basicSalary>=21001&&basicSalary<=42000) {
				incomeTax=(basicSalary*(0.10));
			}else if(basicSalary>=1&&basicSalary<=21000) {
				incomeTax=0;
			}
			double totalSalary=basicSalary+Commutation+HrAllowance+providentFund;
			double payableAmount=totalSalary-incomeTax-providentFund;
			payslipBean.setProvidentFund(providentFund);
			payslipBean.setIncomeTax(incomeTax);
			payslipBean.setTotalSalary(totalSalary);
			payslipBean.setPayableAmount(payableAmount);
			result=payslipDAO.createPayslip(payslipBean);
			return result;
		}else {
			throw new InvalidInputException("INVALID INPUT");
		}
		
	}
	
	public PayslipBean viewPayslip(String empID) {
		PayslipDAO payslipDAO=new PayslipDAO();
		PayslipBean payslipBean=new PayslipBean();
		payslipBean=payslipDAO.fetchPayslip(empID);
		return payslipBean;
	}
}
