package com.wipro.payroll.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import com.wipro.payroll.bean.PayslipBean;
import com.wipro.payroll.util.HibernateUtil;


public class PayslipDAO {
	
	private Session session;
	
	public String createPayslip(PayslipBean payslipBean) {
		SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
		session=sessionFactory.openSession();
		Transaction transaction=session.beginTransaction();
		try {
		session.persist(payslipBean);
		transaction.commit();
		return "SUCCESS";
		}catch(Exception e) {
			transaction.rollback();
			return "FAIL";
		}
		finally {
			session.close();
		}
		
	}
	
	public PayslipBean fetchPayslip(String empID) {
		SessionFactory sessionFactory=HibernateUtil.getSessionFactory();
		session=sessionFactory.openSession();
		Transaction transaction=(Transaction)session.beginTransaction();
		PayslipBean payslip=session.get(PayslipBean.class, empID);
		transaction.commit();
		return payslip;
	}
	
	public boolean payslipExists(String empID) {
		boolean result=true;
		PayslipBean payslip=new PayslipBean();
		payslip=fetchPayslip(empID);
		if(payslip==null) {
			result=false;
		}
		return result;
	}
	
}
