package com.example.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    private static final String username="root";
    private static final String password="1014";
    private static final String url="jdbc:mysql://localhost:3306/";

    public static Connection getConnectionToServer() throws SQLException{
        return DriverManager.getConnection(url,username,password);
    }

    public static Connection getConnection() throws SQLException{
        String dbName=InputUtil.getDbName();
        if(dbName==null){
            throw new SQLException("Database name is null");
        }
        return DriverManager.getConnection(url+dbName,username,password);
    }
}
