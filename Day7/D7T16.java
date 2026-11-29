package Day7;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;

class Product {
    private int productId;
    private String productName;
    private double price;
    private int stockQuantity;

    public Product(int productId, String productName, double price, int stockQuantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return productId + " " + productName + " " + price + " " + stockQuantity;
    }
}

public class D7T16 {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "root");

            Statement st = con.createStatement();

            st.executeUpdate(
                    "create table if not exists products(" +
                    "product_id int primary key," +
                    "product_name varchar(100)," +
                    "price double," +
                    "stock_quantity int)");

            PreparedStatement ps1 = con.prepareStatement(
                    "insert ignore into products values(?,?,?,?)");

            ps1.setInt(1, 101);
            ps1.setString(2, "Laptop");
            ps1.setDouble(3, 55000);
            ps1.setInt(4, 10);
            ps1.executeUpdate();

            ps1.setInt(1, 102);
            ps1.setString(2, "Mobile");
            ps1.setDouble(3, 25000);
            ps1.setInt(4, 20);
            ps1.executeUpdate();

            ps1.setInt(1, 103);
            ps1.setString(2, "Keyboard");
            ps1.setDouble(3, 1500);
            ps1.setInt(4, 50);
            ps1.executeUpdate();

            ps1.setInt(1, 104);
            ps1.setString(2, "Monitor");
            ps1.setDouble(3, 12000);
            ps1.setInt(4, 15);
            ps1.executeUpdate();

            ArrayList<Product> productList = new ArrayList<>();
            HashMap<Integer, Double> priceMap = new HashMap<>();

            PreparedStatement ps2 = con.prepareStatement(
                    "select * from products");

            ResultSet rs = ps2.executeQuery();

            while (rs.next()) {
                Product p = new Product(
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getDouble("price"),
                        rs.getInt("stock_quantity"));

                productList.add(p);
                priceMap.put(p.getProductId(), p.getPrice());
            }

            System.out.println("All Products:");
            for (Product p : productList) {
                System.out.println(p);
            }

            int searchId = 102;
            System.out.println("\nPrice of Product " + searchId + ": "
                    + priceMap.get(searchId));

            System.out.println("\nProducts Costing More Than 5000:");
            for (Product p : productList) {
                if (p.getPrice() > 5000) {
                    System.out.println(p);
                }
            }

            PreparedStatement ps3 = con.prepareStatement(
                    "update products set price=? where product_id=?");

            ps3.setDouble(1, 30000);
            ps3.setInt(2, 102);
            ps3.executeUpdate();

            for (Product p : productList) {
                if (p.getProductId() == 102) {
                    p.setPrice(30000);
                }
            }

            priceMap.put(102, 30000.0);

            System.out.println("\nFinal Product List:");
            for (Product p : productList) {
                System.out.println(p);
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}