package com.wipro.vehicle.service;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.wipro.vehicle.bean.VehicleBean;
import com.wipro.vehicle.dao.VehicleDAO;
import com.wipro.vehicle.util.InvalidInputException;

public class Administrator {

    public String addRecord(VehicleBean vehicleBean) throws Exception {
        VehicleDAO vehicleDao = new VehicleDAO();
        LocalDate rentalDate = vehicleBean.getRentalDate().toLocalDate();
        LocalDate returnDate = vehicleBean.getReturnDate().toLocalDate();
        boolean res = vehicleDao.recordExists( vehicleBean.getCustomerName(), vehicleBean.getRentalDate());
        if (vehicleBean.getCustomerName() == null||vehicleBean.getRentalDate() == null) {
            throw new InvalidInputException();
        }if (vehicleBean.getCustomerName().length()<2) {
            return "INVALID CUSTOMER NAME";
        }
        if (rentalDate.isBefore(LocalDate.now())) {
            return "INVALID DATE";
        }
        if (!returnDate.isAfter(rentalDate)) {
            return "INVALID RETURN DATE";
        }
        if (res) {
        	return "ALREADY EXISTS";}
        String recordId = vehicleDao.generateRecordID(vehicleBean.getCustomerName(),vehicleBean.getRentalDate());
        vehicleBean.setRecordId(recordId);
        return vehicleDao.createRecord(vehicleBean);
    }

    public VehicleBean viewRecord(String customerName, Date rentalDate) throws Exception {
        VehicleDAO vehicleDao = new VehicleDAO();
        return vehicleDao.fetchRecord(customerName, rentalDate);

    }

    public List<VehicleBean> viewAllRecords() throws Exception {
        VehicleDAO vehicleDao = new VehicleDAO();
        return vehicleDao.fetchAllRecords();

    }
}