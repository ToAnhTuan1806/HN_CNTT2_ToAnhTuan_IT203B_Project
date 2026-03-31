package com.ra.store.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/smartphone_store";
    private static final String USER = "root";
    private static final String PASSWORD = "123456$";

    public static Connection getConnection() {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e){
            System.out.println("Không tìm thấy MySQL Driver");
        } catch (SQLException e){
            System.out.println("Kết nối databaase thất bại: "+e.getMessage());
        }
        return null;
    }
}
