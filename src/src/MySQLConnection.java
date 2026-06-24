package src;

import java.sql.*;

public class MySQLConnection {

    private Connection cn = null;

    private final String driver = "com.mysql.cj.jdbc.Driver";
    private final String servidor = "localhost:3306";
    private final String bd = "BD_Boleteria";
    private final String user = "root";
    private final String password = "p0rt4m4ns0";
    private final String url = "jdbc:mysql://" + servidor 
            + "/" + bd
            + "?useSSL=false&serverTimezone=UTC";

    public Connection getConnection() {

        try {
            Class.forName(driver);
            cn = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error al conectar a BD: " + e.getMessage());
        }

        return cn;
    }
}
