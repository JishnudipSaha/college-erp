package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    static final String URL =
            "jdbc:mysql://localhost:3306/college_erp";

    static final String USER = "root";
    static final String PASSWORD = "your_password_here";

    public static Connection connect() {

        try {
            Connection con =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database Connected");

            return con;

        } catch(Exception e) {
            System.out.println(e);
        }

        return null;
    }
}