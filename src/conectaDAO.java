/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectaDAO {

    public Connection connectDB() throws SQLException {
        String url = System.getProperty("db.url", "jdbc:mysql://localhost:3306/uc11");
        String usuario = System.getProperty("db.user", "root");
        String senha = System.getProperty("db.password", "");

        return DriverManager.getConnection(url, usuario, senha);
    }

}
