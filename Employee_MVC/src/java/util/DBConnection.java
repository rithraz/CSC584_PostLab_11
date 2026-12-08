/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
import java.sql.*;
/**
 *
 * @author user
 */
public class DBConnection {
    
    private static final String URL = "jdbc:derby://localhost:1527/emp";
    private static final String USER = "app";
    private static final String PASS = "app";
    
    public static Connection getConnection()throws SQLException{
        try{
            Class.forName("org.apache.derby.jdbc.ClientDriver");
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL,USER,PASS);
        
    }    
}
