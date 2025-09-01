package com.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtility {
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Yuvi@8627";
    private static final String URL = "jdbc:mysql://localhost:3306/bank_db";
    private static Connection con;

    private DBUtility() {}

    public static Connection getDBConnection() {
        try {
            if (con != null && !con.isClosed()) {
                return con;
            } else {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            }
        } catch (Exception e) {
            System.out.println("Exception in DBUtility: " + e);
        }
        return con;
    }
}
