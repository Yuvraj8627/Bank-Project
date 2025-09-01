package com.controller;

import com.dao.AccountDAO;
import com.model.Account;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/AddAccount")
public class AddAccount extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
   

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 try {
			    long accNum = Long.parseLong(request.getParameter("accountNumber"));
	            String holderName = request.getParameter("holderName");
	            String bankName = request.getParameter("bankName");
	            double balance = Double.parseDouble(request.getParameter("balance"));

	            Account account = new Account(accNum, holderName, bankName, balance);

	            AccountDAO dao = new AccountDAO();
	            int result = dao.addAccount(account);

	            if (result > 0) {
	                response.sendRedirect("ListAccounts");
	            } else {
	                response.getWriter().println("Failed to add account.");
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	            response.getWriter().println("Error: " + e.getMessage());
	        }
		
	}

}
