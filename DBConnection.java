package DBConnection;


import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // ================= Database Details ================= //

    private static final String URL = "jdbc:mysql://localhost:3306/busbooking";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    // ==================================================== //

    private static Connection con = null;

    // Private Constructor
//    private DBConnection() {
//    }

    // Return Database Connection
    public static Connection getConnection() {

        try {

            if (con == null || con.isClosed()) {

                Class.forName("com.mysql.cj.jdbc.Driver");

                con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

              //  System.out.println("Database Connected Successfully...");

            }

        } catch (ClassNotFoundException e) {

            System.out.println(" JDBC Driver Not Found.");

        } catch (SQLException e) {

            System.out.println("Database Connection Failed.");
            System.out.println(e.getMessage());

        }

        return con;
    }


    // Close Connection
    public static void closeConnection() {

        try {

            if (con != null && !con.isClosed()) {

                con.close();
                System.out.println("Database Connection Closed.");

            }

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

    }

}
