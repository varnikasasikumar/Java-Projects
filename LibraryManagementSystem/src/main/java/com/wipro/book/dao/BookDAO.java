package com.wipro.book.dao;
import com.wipro.book.bean.*;
import com.wipro.book.util.DBUtil;

import java.util.*;
import java.sql.*;

public class BookDAO {
	Connection con=null;
public BookBean fetchBook(String isbn) {
	BookBean bookBean=null;
	AuthorDAO authorDao=new AuthorDAO();
	try {
		con=DBUtil.getDBConnection();
		String query="SELECT * FROM BOOT_TBL WHERE ISBN=?";
		PreparedStatement ps=con.prepareStatement(query);
		ResultSet rs=ps.executeQuery();
		bookBean=new BookBean();
		while(rs.next()) {
			bookBean.setIsbn(rs.getString("ISBN"));
			bookBean.setBookName(rs.getString("Book_title"));
			bookBean.setBookType(rs.getString("Book_type").charAt(0));
			bookBean.setCost(rs.getFloat("cost"));
			bookBean.setAuthor(authorDao.getAuthor(rs.getString("ISBN")));
		}
	}catch(Exception e) {
		e.printStackTrace();
	}
	return bookBean;
}

public int createBean(BookBean bookBean) {
	Connection con=null;
	try {
		con=DBUtil.getDBConnection();
		String query="INSERT INTO BOOK_TBL VALUES(?,?,?,?,?)";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, bookBean.getIsbn());
		ps.setString(2, bookBean.getBookName());
		ps.setString(3, String.valueOf(bookBean.getBookType()));
		ps.setInt(4, bookBean.getAuthor().getAuthorCode());
		ps.setDouble(5,bookBean.getCost());
		ps.executeUpdate();
	}catch(Exception e) {
		e.printStackTrace();
		return 0;
	}
	return 1;
}
}
