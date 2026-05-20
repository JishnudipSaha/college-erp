package database;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseConnection {

    public static Connection connect() {

        try {
            Properties props = new Properties();
            props.load(new FileInputStream("config.properties"));

            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String password = props.getProperty("db.password");

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected");

            return con;

        } catch(Exception e) {
            System.out.println(e);
        }

        return null;
    }
}
