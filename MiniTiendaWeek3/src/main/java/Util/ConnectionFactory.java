/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

import java.sql.*;
import java.io.InputStream;
import java.util.Properties;

/**
 *
 * @author Coder
 */
public class ConnectionFactory {
    private static final String PROPS_FILE = "util/db.properties";

    public static Connection getConnection() throws SQLException {
        try (InputStream input = ConnectionFactory.class.getResourceAsStream(PROPS_FILE)) {
            Properties props = new Properties();
            props.load(input);
            String url = props.getProperty("url");
            String user = props.getProperty("user");
            String password = props.getProperty("password");
            String driver = props.getProperty("driver");
            Class.forName(driver);
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            throw new SQLException("Error al conectar: " + e.getMessage(), e);
        }
    }
}
