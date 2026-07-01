package com.wipro.bus.dao;

import com.wipro.bus.util.*;
import java.util.*;
import com.wipro.bus.bean.*;
import java.sql.*; 

public class ScheduleDAO  {	
	public String createSchedule(ScheduleBean scheduleBean) throws Exception {
	    String result = "FAIL";

	    try {
	        Connection con = DBUtil.getDBConnection();

	        String query = "INSERT INTO SCHEDULE_TBL(SCHEDULEID,SOURCE,DESTINATION,STARTTIME,ARRIVALTIME) VALUES(?,?,?,?,?)";

	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setString(1, scheduleBean.getScheduleId());
	        ps.setString(2, scheduleBean.getSource());
	        ps.setString(3, scheduleBean.getDestination());
	        ps.setString(4, scheduleBean.getStartTime());
	        ps.setString(5, scheduleBean.getArrivalTime());

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            result = "SUCCESS";
	        }

	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	        result = "FAIL";
	    }

	    return result;
	}

public String generateID(String source,String destination) throws Exception {
	String Id="";
	try {
		Connection con = DBUtil.getDBConnection();
		String src=source.substring(0,2).toUpperCase();
		String des=destination.substring(0,2).toUpperCase();
		Statement st=con.createStatement();
		String query1="SELECT SCHEDULE_SEQ.NEXTVAL FROM DUAL";
		ResultSet rs=st.executeQuery(query1);
		int res=0;
		while(rs.next()) {
			res=rs.getInt(1);
		}
		Id=src+des+res;
	}catch(Exception e){
		e.printStackTrace();
	}
	return Id;
}

public ArrayList<ScheduleBean>viewSchedule(String source, String destination ) throws Exception{
	ArrayList<ScheduleBean> list= new ArrayList<>();
	try {
		Connection con=DBUtil.getDBConnection();
		String query2="SELECT * FROM SCHEDULE_TBL WHERE SOURCE=? AND DESTINATION=?";
		PreparedStatement ps=con.prepareStatement(query2);
		ps.setString(1,source);
		ps.setString(2,destination);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			ScheduleBean sb=new ScheduleBean();
			sb.setScheduleId(rs.getString("SCHEDULEID"));
			sb.setSource(rs.getString("SOURCE"));
			sb.setDestination(rs.getString("DESTINATION"));
			sb.setStartTime(rs.getString("STARTTIME"));
			sb.setArrivalTime(rs.getString("ARRIVALTIME"));
			list.add(sb);
		}
		con.close();
		if(list.isEmpty()) {
			return null;
		}
	}catch(Exception e) {
		e.printStackTrace();
	}
	return list;
}
}
