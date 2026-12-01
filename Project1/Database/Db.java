package Project1.Database;

import java.sql.*;

public class Db {
  public static void connection() throws SQLException {
    try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/day6","root","password@123")) {
      System.out.println("connection successful");
    }
  }
}

