package com.wipro.book.util;

import java.sql.*;
public class DBUtil {
public static Connection getDBConnection() throws Exception{
	Class.forName("oracle.jdbc.driver.oracleDriver");
	return DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","\"C##VARNIKA\"","varnika123");
}
}
