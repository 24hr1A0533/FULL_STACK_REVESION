package Day7;

import java.sql.*;
import java.util.Map;
import java.util.TreeMap;

class Customer {
    private int customerId;
    private String customerName;
    private String phoneNumber;
    private String city;

    public Customer(int customerId, String customerName, String phoneNumber, String city) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.city = city;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getCity() {
        return city;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return customerId + " " + customerName + " " + phoneNumber + " " + city;
    }
}

public class D7T14 {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "root");

            Statement st = con.createStatement();

            st.executeUpdate(
                    "create table if not exists customers(" +
                    "customer_id int primary key," +
                    "customer_name varchar(100)," +
                    "phone_number varchar(15)," +
                    "city varchar(50))");

            st.executeUpdate("insert ignore into customers values(101,'Kiran','9876543210','Hyderabad')");
            st.executeUpdate("insert ignore into customers values(102,'Sneha','9876543211','Warangal')");
            st.executeUpdate("insert ignore into customers values(103,'Arjun','9876543212','Karimnagar')");
            st.executeUpdate("insert ignore into customers values(104,'Priya','9876543213','Nizamabad')");

            TreeMap<Integer, Customer> customers = new TreeMap<>();

            ResultSet rs = st.executeQuery("select * from customers");

            while (rs.next()) {
                Customer c = new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("customer_name"),
                        rs.getString("phone_number"),
                        rs.getString("city"));

                customers.put(c.getCustomerId(), c);
            }

            System.out.println("Customers in Ascending Order:");

            for (Map.Entry<Integer, Customer> entry : customers.entrySet()) {
                System.out.println(entry.getValue());
            }

            int searchId = 102;

            System.out.println("\nSearch Customer:");
            Customer c = customers.get(searchId);

            if (c != null) {
                System.out.println(c);
            }

            System.out.println("\nFirst Customer ID: " + customers.firstKey());
            System.out.println("Last Customer ID: " + customers.lastKey());

            PreparedStatement ps = con.prepareStatement(
                    "update customers set phone_number=? where customer_id=?");

            ps.setString(1, "9999999999");
            ps.setInt(2, 103);

            ps.executeUpdate();

            if (customers.containsKey(103)) {
                customers.get(103).setPhoneNumber("9999999999");
            }

            System.out.println("\nAll Customers:");

            for (Map.Entry<Integer, Customer> entry : customers.entrySet()) {
                System.out.println(entry.getValue());
            }

            System.out.println("\nTotal Customers: " + customers.size());

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
