
package cms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Database connection details
    private static final String URL =
            "jdbc:mariadb://localhost:3306/course_management?sslMode=disable";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Establish Database Connection
    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
