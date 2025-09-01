package com.controller;

import com.dao.AccountDAO;
import com.model.Account;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ReadAccount")
public class ReadAccount extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		try {
			long accNum = Long.parseLong(request.getParameter("accNum"));

			AccountDAO dao = new AccountDAO();
			Account account = dao.getAccountByNumber(accNum);

			out.println("<html><head><title>Account Details</title></head><body>");
			out.println("<h1>Account Details</h1>");

			if (account != null) {
				out.println("<table border='1' cellpadding='10'>");
				out.println("<tr><th>Field</th><th>Value</th></tr>");
				out.println("<tr><td>Account Number</td><td>" + account.getAccountNumber() + "</td></tr>");
				out.println("<tr><td>Holder Name</td><td>" + account.getHolderName() + "</td></tr>");
				out.println("<tr><td>Bank Name</td><td>" + account.getBankName() + "</td></tr>");
				out.println("<tr><td>Balance</td><td>" + account.getBalance() + "</td></tr>");
				out.println("</table>");
			} else {
				out.println("<h3>No account found with number: " + accNum + "</h3>");
			}

			out.println("<br><a href='ListAccounts'>Back to List</a>");
			out.println("</body></html>");

		} catch (Exception e) {
			out.println("<h3>Error: " + e.getMessage() + "</h3>");
			out.println("<a href='ListAccounts'>Back to List</a>");
		}
	}
}
