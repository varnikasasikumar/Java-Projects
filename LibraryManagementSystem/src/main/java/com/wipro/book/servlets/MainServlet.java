package com.wipro.book.servlets;
import com.wipro.book.service.*;
import com.wipro.book.dao.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

import com.wipro.book.bean.*;
@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public String addBook(HttpServletRequest request) {
		String result="";
		try {
		BookBean bookBean=new BookBean();
		bookBean.setBookName(request.getParameter("bookname"));
		bookBean.setBookType(String.valueOf(request.getParameter("booktype")).charAt(0));
		bookBean.setIsbn(request.getParameter("isbn"));
		bookBean.setCost(Float.parseFloat(request.getParameter("cost")));
		AuthorDAO authorDao=new AuthorDAO();
		bookBean.setAuthor(authorDao.getAuthor(request.getParameter("authorname")));
		Administrator ad=new Administrator();
		result=ad.addBook(bookBean);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	public BookBean viewBooks(HttpServletRequest request){
    	BookBean bookBean=null;
    	try {
    		Administrator administrator=new Administrator();
    		bookBean=administrator.viewBook(request.getParameter("isbn"));
    	}catch(Exception e) {
    		e.printStackTrace();
    		return null;
    	}
    	return bookBean;
    }
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operations=request.getParameter("operations");
		String result="";
		if(operations.equals("AddBooks")) {
			result=addBook(request);
			if(result.equals("SUCCESS")) {
				response.sendRedirect("Menu.html");
			}else if(result.equals("FAILURE")) {
				response.sendRedirect("Failure.html");
			}else if(result.equals("INVALID")) {
				response.sendRedirect("Invalid.html");
			}
		}else {
			BookBean bookBean=null;
			bookBean=viewBooks(request);
			if(bookBean==null) {
				response.sendRedirect("Invalid.html");
			}else {
				request.setAttribute("bookBean", bookBean);
				request.getRequestDispatcher("View.jsp").forward(request, response);
			}
		}
	}

}
