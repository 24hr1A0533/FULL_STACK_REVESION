package Day8.task1;

import java.sql.*;
import java.util.Scanner;

import Day6.DBConnection;

public class ProductManagement {

    public static void insertProduct(Connection con, Scanner sc) {
        try {
            System.out.println("Enter Product ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Product Name:");
            String name = sc.nextLine();

            System.out.println("Enter Category:");
            String category = sc.nextLine();

            System.out.println("Enter Price:");
            double price = sc.nextDouble();

            System.out.println("Enter Stock Quantity:");
            int quantity = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                    "insert into products values(?,?,?,?,?)");

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, category);
            ps.setDouble(4, price);
            ps.setInt(5, quantity);

            ps.executeUpdate();

            System.out.println("Product Added Successfully");

            ps.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void displayProducts(Connection con) {
        try {

            PreparedStatement ps = con.prepareStatement(
                    "select * from products");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("product_id") + " " +
                        rs.getString("product_name") + " " +
                        rs.getString("category") + " " +
                        rs.getDouble("price") + " " +
                        rs.getInt("stock_quantity"));
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void updateProduct(Connection con, Scanner sc) {
        try {

            System.out.println("Enter Product ID:");
            int id = sc.nextInt();

            System.out.println("Enter New Price:");
            double price = sc.nextDouble();

            PreparedStatement ps = con.prepareStatement(
                    "update products set price=? where product_id=?");

            ps.setDouble(1, price);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Product Updated Successfully");

            ps.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void deleteProduct(Connection con, Scanner sc) {
        try {

            System.out.println("Enter Product ID:");
            int id = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                    "delete from products where product_id=?");

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Product Deleted Successfully");

            ps.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Connection con = DBConnection.getConnection();

        int choice;

        do {

            System.out.println("\n1.Add Product");
            System.out.println("2.View Products");
            System.out.println("3.Update Product");
            System.out.println("4.Delete Product");
            System.out.println("5.Exit");

            System.out.println("Enter Choice:");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    insertProduct(con, sc);
                    break;

                case 2:
                    displayProducts(con);
                    break;

                case 3:
                    updateProduct(con, sc);
                    break;

                case 4:
                    deleteProduct(con, sc);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        try {
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}