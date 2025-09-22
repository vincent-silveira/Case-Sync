package utility.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {


    // private fields for login values
    private static final String URL = "jdbc:mysql://localhost:3306/case_sync_db";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    protected static Connection conn; // Protected to be inherited

    // Ensure connection is established once
    static {
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database Connected Successfully!");
        } catch (SQLException e) {
            System.out.println("Database Connection Error!");
            e.printStackTrace();
        }
    }

    // Call when the application ends
    public static void closeConnection() {
        if (conn != null) {
            try {
                conn.close();
                System.out.println("Database Connection Closed.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
