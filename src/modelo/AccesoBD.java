package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ResourceBundle;

public class AccesoBD {

    private static String urlBD;
    private static String userBD;
    private static String passwordBD;

    static {
        try {
            ResourceBundle config = ResourceBundle.getBundle("configClase");
            urlBD = config.getString("Conn");
            userBD = config.getString("DBUser");
            passwordBD = config.getString("DBPass");

            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(urlBD, userBD, passwordBD);
    }
}
