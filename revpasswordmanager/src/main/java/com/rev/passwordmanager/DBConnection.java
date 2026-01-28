package com.rev.passwordmanager;

//connects java to mysql db
import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/rev_password_manager";
    private static final String USER = "root";
    private static final String PASS = "root"; // change if needed

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
