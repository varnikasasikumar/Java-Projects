package com.wipro.payroll.util;

public class InvalidInputException extends Exception {
	private String msg ="INVALID INPUT";
    public InvalidInputException(String message) {
        this.msg = message;
    }
    public String toString() {
    	return msg;
    }
}