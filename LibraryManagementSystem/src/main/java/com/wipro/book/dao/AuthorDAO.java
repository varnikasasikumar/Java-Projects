package com.wipro.book.dao;

import com.wipro.book.bean.*;
import com.wipro.book.util.DBUtil;

import java.util.*;
import java.sql.*;
public class AuthorDAO {
	Connection con=null;
public	AuthorBean getAuthor(int authorCode) {
		AuthorBean authorBean=null;
		try {
			authorBean=new AuthorBean();
			con=DBUtil.getDBConnection();
			String query="SELECT * FROM AUTHOR_TBL WHERE AUTHOR_CODE=?";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1, authorCode);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				authorBean.setAuthorCode(rs.getInt("Author_code"));
				authorBean.setAuthorName(rs.getString("Author_name"));
				authorBean.setContactNo(rs.getLong("Contact_no"));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return authorBean;
	}

public AuthorBean getAuthor(String authorName) {
	AuthorBean authorBean=null;
	try {
		authorBean=new AuthorBean();
		con=DBUtil.getDBConnection();
		String query="SELECT * FROM AUTHOR_TBL WHERE Author_name=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, authorName);
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			authorBean.setAuthorCode(rs.getInt("Author_code"));
			authorBean.setAuthorName(rs.getString("Author_name"));
			authorBean.setAuthorName(rs.getString("Contact_no"));
		}
	}catch(Exception e) {
		e.printStackTrace();
	}
	return authorBean;
}
}
