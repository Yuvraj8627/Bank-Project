package com.controller;

import com.dao.AccountDAO;
import com.model.Account;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/EditAccount")
public class EditAccount extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		long accNo = Long.parseLong(request.getParameter("accNum"));
        AccountDAO dao = new AccountDAO();
        Account acc = dao.getAccountByNumber(accNo); 

        if (acc == null) {
            response.getWriter().println("Account not found");
            return;
        }

        request.setAttribute("account", acc);
        request.getRequestDispatcher("editAccount.jsp").forward(request, response);
    }

	

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
