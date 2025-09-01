package com.controller;

import com.dao.AccountDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/DeleteAccount")
public class DeleteAccount extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            long accNum = Long.parseLong(request.getParameter("accNum")); 
            AccountDAO dao = new AccountDAO();
            int result = dao.deleteAccount(accNum);

            if (result > 0) {
                response.sendRedirect("ListAccounts");
            } else {
                response.getWriter().println("Failed to delete account.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}
