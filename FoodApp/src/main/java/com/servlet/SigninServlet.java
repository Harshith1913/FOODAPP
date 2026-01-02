package com.servlet;

import java.io.IOException;

import com.FDA.DAOimpl.UserDAOImpl;
import com.FDA.models.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/callSignuppage")
public class SigninServlet extends HttpServlet {
	
	@Override
	public void doPost(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException{
		
		String email=req.getParameter("email");
		String name=req.getParameter("name");
		String password=req.getParameter("password");
		
		User user=new User();
		user.setEmail(email);
		user.setUserName(name);
		user.setPassword(password);
		UserDAOImpl udao = new UserDAOImpl();
		
		
		resp.setContentType("text/html");
		
		if(udao.checkDB(email)) {
			RequestDispatcher rd=req.getRequestDispatcher("login.html");
			rd.include(req, resp);
		}
		else {
			udao.insertUserDetials(user);
			RequestDispatcher rd=req.getRequestDispatcher("login.html");
			rd.include(req, resp);
			
		}
		
		
		
		
		
		
		
	}

}
