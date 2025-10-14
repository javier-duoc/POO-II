package database;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;





/**
 *
 * @author javie
 */
public final class DatabaseConnection {
    
    
    private static  DatabaseConnection INSTANCE = new DatabaseConnection();
    
    private Connection conn;
    
   
    
    private static final String URL = "jdbc:mysql://localhost:3306/CompuTec";
    private static final String USER = "root";
    private static final String PASS = "24Dejuni@";
    
    public DatabaseConnection() {}
    
    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
    
    public static boolean ping() {
        try (Connection cn = getConexion();
                var st = cn.createStatement();
                var rs = st.executeQuery("SELECT 1")) {
            return rs.next();
        } catch (SQLException e) {
            System.err.println("Ping falló: " + e.getMessage());
            return false;
        }   
    }
    
    public static Connection get() {
        return INSTANCE.conn;
       

    }
    
    //Aplicamos Singleton
    private static DatabaseConnection getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new DatabaseConnection();
        }
        return INSTANCE;
    }
}
