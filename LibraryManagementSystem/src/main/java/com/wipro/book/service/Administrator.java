package com.wipro.book.service;

import com.wipro.book.bean.*;
import com.wipro.book.dao.*;
public class Administrator {
public String  addBook(BookBean bookBean) {
	String result="";
	try {
		if(bookBean!=null&&bookBean.getBookName()!=null&&bookBean.getIsbn()!=null&&!String.valueOf(bookBean.getBookType()).equals(" ")&&bookBean.getCost()>0&&bookBean.getAuthor().getAuthorName()!=null) {
			BookDAO b=new BookDAO();
			int res=b.createBean(bookBean);
			if(res==0) {
				result="FAILURE";
			}else {
				result="SUCCESS";
			}
		}
		else {
			return "INVALID";
		}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return result;
}

public BookBean viewBook(String isbn) {
	BookDAO bookDao=new BookDAO();
	BookBean bookBean=null;
	bookBean=bookDao.fetchBook(isbn);
	return bookBean;
}
}
