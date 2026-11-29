package Day7;

import java.sql.*;
import java.util.Map;
import java.util.TreeMap;

public class D7T17 {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "password@123");

            Statement st = con.createStatement();

            st.executeUpdate(
                    "create table if not exists employees(" +
                    "employee_id int primary key," +
                    "employee_name varchar(100)," +
                    "department varchar(50)," +
                    "salary double)");

            PreparedStatement ps1 = con.prepareStatement(
                    "insert ignore into employees values(?,?,?,?)");

            ps1.setInt(1, 101);
            ps1.setString(2, "Kiran");
            ps1.setString(3, "IT");
            ps1.setDouble(4, 45000);
            ps1.executeUpdate();

            ps1.setInt(1, 102);
            ps1.setString(2, "Sneha");
            ps1.setString(3, "HR");
            ps1.setDouble(4, 55000);
            ps1.executeUpdate();

            ps1.setInt(1, 103);
            ps1.setString(2, "Arjun");
            ps1.setString(3, "Finance");
            ps1.setDouble(4, 65000);
            ps1.executeUpdate();

            ps1.setInt(1, 104);
            ps1.setString(2, "Priya");
            ps1.setString(3, "IT");
            ps1.setDouble(4, 50000);
            ps1.executeUpdate();

            TreeMap<Integer, Double> salaryMap = new TreeMap<>();

            PreparedStatement ps2 = con.prepareStatement(
                    "select employee_id, salary from employees");

            ResultSet rs = ps2.executeQuery();

            while (rs.next()) {
                salaryMap.put(
                        rs.getInt("employee_id"),
                        rs.getDouble("salary"));
            }

            System.out.println("Employee Salary Records:");
            for (Map.Entry<Integer, Double> entry : salaryMap.entrySet()) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }

            int searchId = 102;
            System.out.println("\nSalary of Employee " + searchId + ": "
                    + salaryMap.get(searchId));

            double highest = Double.MIN_VALUE;
            double lowest = Double.MAX_VALUE;
            double total = 0;

            for (double salary : salaryMap.values()) {
                if (salary > highest)
                    highest = salary;

                if (salary < lowest)
                    lowest = salary;

                total += salary;
            }

            System.out.println("\nHighest Salary: " + highest);
            System.out.println("Lowest Salary: " + lowest);
            System.out.println("Average Salary: " + (total / salaryMap.size()));

            System.out.println("\nEmployees Earning Above 50000:");

            PreparedStatement ps3 = con.prepareStatement(
                    "select * from employees where salary > ?");

            ps3.setDouble(1, 50000);

            ResultSet rs2 = ps3.executeQuery();

            while (rs2.next()) {
                System.out.println(
                        rs2.getInt("employee_id") + " " +
                        rs2.getString("employee_name") + " " +
                        rs2.getDouble("salary"));
            }

            PreparedStatement ps4 = con.prepareStatement(
                    "update employees set salary=? where employee_id=?");

            ps4.setDouble(1, 70000);
            ps4.setInt(2, 101);
            ps4.executeUpdate();

            salaryMap.put(101, 70000.0);

            System.out.println("\nUpdated Salary Records:");
            for (Map.Entry<Integer, Double> entry : salaryMap.entrySet()) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}