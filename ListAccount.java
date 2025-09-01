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
import java.util.List;

@WebServlet("/ListAccounts")
public class ListAccount extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		AccountDAO dao = new AccountDAO();
		List<Account> list = dao.getAllAccounts();

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		out.println("<html><head><title>Bank Accounts</title></head><body>");

		out.println("<h1>Bank Accounts</h1>");

		
		out.println("<a href='addAccount.html' style='color: blue; font-size: 16px;'>Add New Account</a><br><br>");

		
		out.println("<form action='ReadAccount' method='get'>");
		out.println("<label><b>View Account:</b></label> ");
		out.println("<input type='text' name='accNum' placeholder='Enter Account Number' required>");
		out.println("<input type='submit' value='View'>");
		out.println("</form><br>");

		
		out.println("<table border='1' cellpadding='10'>");
		out.println("<tr><th>Account Number</th><th>Holder Name</th><th>Bank Name</th><th>Balance</th><th>Actions</th></tr>");

		
		for (Account account : list) {
			out.println("<tr>");
			out.println("<td>" + account.getAccountNumber() + "</td>");
			out.println("<td>" + account.getHolderName() + "</td>");
			out.println("<td>" + account.getBankName() + "</td>");
			out.println("<td>" + account.getBalance() + "</td>");

			out.println("<td>"
				+ "<a href='EditAccount?accNum=" + account.getAccountNumber() + "'>Edit</a> | "
				+ "<a href='DeleteAccount?accNum=" + account.getAccountNumber() + "' onclick='return confirm(\"Are you sure?\");'>Delete</a>"
				+ "</td>");

			out.println("</tr>");
		}
		out.println("</table>");

		out.println("</body></html>");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}
}
