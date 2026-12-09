
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pawspace.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author MyBook Hype AMD
 */
public class DBConnector {

    private static final String URL =
        "jdbc:mysql://localhost:3306/pawspace";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {

        Connection Connect = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connect = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "Driver MySQL tidak ditemukan!", e
            );
        }

        return Connect;
    }
}
