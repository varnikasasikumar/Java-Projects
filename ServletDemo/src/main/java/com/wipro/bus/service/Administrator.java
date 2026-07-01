package com.wipro.bus.service;
import com.wipro.bus.bean.*;
import java.util.*;
import com.wipro.bus.dao.*;
public class Administrator {
public String addSchedule(ScheduleBean scheduleBean) {
	String result="";
	try {
		String src=scheduleBean.getSource();
		String des=scheduleBean.getDestination();
	if(src.equals(des)) {
		return "Source and Destination Same";
	}
	ScheduleDAO d=new ScheduleDAO();
	String ID=d.generateID(src,des);
	scheduleBean.setScheduleId(ID);
	result=d.createSchedule(scheduleBean);
	}catch(Exception e) {
		e.printStackTrace();
	}
	return result;
}

public ArrayList<ScheduleBean>viewSchedule(String source,String destination){
	ArrayList<ScheduleBean>list=new ArrayList();
	try {
		ScheduleDAO sd=new ScheduleDAO();
		list=sd.viewSchedule(source, destination);
	}catch(Exception e) {
		e.printStackTrace();
	}
	return list;
}
}
