package Day8.task1;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/store_db",
                    "root",
                    "password@123");
        } catch (Exception e) {
            System.out.println(e);
        }

        return con;
    }
}