
package src;

import java.sql.*;

public class SQLServerConnection {

    private Connection cn = null;

    private final String driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    private final String bd = "BD_Boleteria";
    private final String servidor = "DESKTOP-P99LE3N\\SQLEXPRESS";
    private final String user = "Sebastian";
    private final String password = "Sebastian";
    private final String url = "jdbc:sqlserver://" + servidor
            + ";databaseName=" + bd
            + ";encrypt=true"
            + ";trustServerCertificate=true"
            + ";user=" + user
            + ";password=" + password;

    public Connection getConnection() {

        try {
            Class.forName(driver);
            cn = DriverManager.getConnection(url);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error al conectar a BD: " + e.getMessage());
        }

        return cn;
    }
}
