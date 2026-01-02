package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.FDA.DAOimpl.UserDAOImpl;
import com.FDA.models.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callLoginpage")
public class LoginServlet extends HttpServlet {
	int count = 3;
	
	@Override
	public void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException,IOException {
		
		String email=req.getParameter("email");
		String name=req.getParameter("name");
		String password=req.getParameter("password");
		
		User user=new User();
		user.setEmail(email);
		user.setUserName(name);
		user.setPassword(password);
		UserDAOImpl udao = new UserDAOImpl();
		//PrintWriter out=resp.getWriter();
		
		resp.setContentType("text/html");
		HttpSession session=req.getSession();
		session.setAttribute("user", user);
		if(udao.checkDB(email)) {
			String userOriginalPassword = udao.getPassword(email);
			if(password.equals(userOriginalPassword)) {
				resp.sendRedirect("restaurant");
			}
			else if(count >=0){
				//out.println("check your password once again it is incorrect"+"\n And u have only "+count+" more chances");
				count--;
			}
			else {
				//out.print("your acount is blocked , contact with technical support ");
			}
		}
		else {
			resp.sendRedirect("signup.html");
			
		}
		
	}
	
	
	
}
