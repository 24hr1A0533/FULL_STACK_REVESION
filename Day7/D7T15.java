package Day7;

import java.sql.*;
import java.util.LinkedHashSet;

public class D7T15 {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "root");

            Statement st = con.createStatement();

            st.executeUpdate(
                    "create table if not exists students(" +
                    "student_id int primary key," +
                    "student_name varchar(100)," +
                    "department varchar(50))");

            st.executeUpdate("insert ignore into students values(101,'Kiran','CSE')");
            st.executeUpdate("insert ignore into students values(102,'Sneha','ECE')");
            st.executeUpdate("insert ignore into students values(103,'Arjun','CSE')");
            st.executeUpdate("insert ignore into students values(104,'Kiran','EEE')");

            LinkedHashSet<String> studentNames = new LinkedHashSet<>();

            ResultSet rs = st.executeQuery("select * from students");

            while (rs.next()) {
                studentNames.add(rs.getString("student_name"));
            }

            System.out.println("Unique Student Names:");
            for (String name : studentNames) {
                System.out.println(name);
            }

            String searchName = "Sneha";
            System.out.println("\nStudent Exists: " +
                    studentNames.contains(searchName));

            studentNames.add("Priya");

            System.out.println("\nAfter Adding Priya:");
            for (String name : studentNames) {
                System.out.println(name);
            }

            studentNames.remove("Arjun");

            System.out.println("\nAfter Removing Arjun:");
            for (String name : studentNames) {
                System.out.println(name);
            }

            System.out.println("\nTotal Unique Student Names: "
                    + studentNames.size());

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}