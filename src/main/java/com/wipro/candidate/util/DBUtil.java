package com.wipro.candidate.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    public static Connection getDBConn() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/candidate_db",
                "root",
                "sai585"
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
