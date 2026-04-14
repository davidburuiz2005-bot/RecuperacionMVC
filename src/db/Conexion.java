package db;
import java.sql.*;

public class Conexion {
    private String url = "jdbc:mysql://localhost:3306/imc";
    private String user = "root";
    private String pass = "";

    public Connection getConnection(){
        try { return DriverManager.getConnection(url, user, pass); }
        catch(Exception e) { return null; }
    }
}