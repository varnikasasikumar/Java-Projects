package com.wipro.payroll.bean;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="PAYSLIP_TB")
public class PayslipBean {

	@Id
	private String empId;
	@Column(name="MONTH")
	private String month;
	@Column(name="YEAR")
	private String year;
	@Column(name="BASIC")
	private  double basic;
	@Column(name="COMMUTATION") 
	private double commutation;
	@Column(name="HRALLOWANCE") 
	private double hrAllowance;
	@Column(name="PROVIDENTFUND")
	private double providentFund;
	@Column(name="TOTAL_SALARY") 
	private double totalSalary;
	@Column(name="INCOME_TAX")
	private double incomeTax;
	@Column(name="PAYABLE_AMOUNT")
	private double payableAmount;
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public double getBasic() {
		return basic;
	}
	public void setBasic(double basic) {
		this.basic = basic;
	}
	public double getCommutation() {
		return commutation;
	}
	public void setCommutation(double commutation) {
		this.commutation = commutation;
	}
	public double getHrAllowance() {
		return hrAllowance;
	}
	public void setHrAllowance(double hrAllowance) {
		this.hrAllowance = hrAllowance;
	}
	public double getProvidentFund() {
		return providentFund;
	}
	public void setProvidentFund(double providentFund) {
		this.providentFund = providentFund;
	}
	public double getTotalSalary() {
		return totalSalary;
	}
	public void setTotalSalary(double totalSalary) {
		this.totalSalary = totalSalary;
	}
	public double getIncomeTax() {
		return incomeTax;
	}
	public void setIncomeTax(double incomeTax) {
		this.incomeTax = incomeTax;
	}
	public double getPayableAmount() {
		return payableAmount;
	}
	public void setPayableAmount(double payableAmount) {
		this.payableAmount = payableAmount;
	}
	
	
}
