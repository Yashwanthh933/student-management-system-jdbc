package db;

import java.sql.*;
import java.io.*;
import java.util.Properties;

public class DBConnection {
    private static Connection conn;

    private DBConnection() {
    }

    public static Connection createConnection() throws SQLException, IOException {
        if(conn == null) {

            Properties props =

                    new Properties();

            FileInputStream fis =

                    new FileInputStream(

                            "src/config.properties");

            props.load(fis);

            String url =

                    props.getProperty("db.url");

            String username =

                    props.getProperty(

                            "db.username");

            String password =

                    props.getProperty(

                            "db.password");

            conn =

                    DriverManager.getConnection(

                            url,

                            username,

                            password);
            System.out.println("connection successfull");

        }
        return conn;
    }

    public static Connection changeConnection() throws SQLException, IOException {
        conn = createConnection();
        return conn;
    }

    public static Connection getConn() {
        return conn;
    }
}