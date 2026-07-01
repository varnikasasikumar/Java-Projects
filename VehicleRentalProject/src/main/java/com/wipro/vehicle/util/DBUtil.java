package com.wipro.vehicle.util;

import java.sql.*;

public class DBUtil {
public static Connection getDBConnection() throws Exception{
	Class.forName("oracle.jdbc.driver.OracleDriver");
	return DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","C##lab_user","lab_pwd");
}
}
