package Day7;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;

class Book {
    private int bookId;
    private String bookName;
    private String author;
    private String category;
    private int availableCopies;

    public Book(int bookId, String bookName, String author, String category, int availableCopies) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.category = category;
        this.availableCopies = availableCopies;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    @Override
    public String toString() {
        return bookId + " " + bookName + " " + author + " " + category + " " + availableCopies;
    }
}

public class D7T18 {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "password@123");

            Statement st = con.createStatement();

            st.executeUpdate(
                    "create table if not exists books(" +
                    "book_id int primary key," +
                    "book_name varchar(100)," +
                    "author varchar(100)," +
                    "category varchar(50)," +
                    "available_copies int)");

            PreparedStatement ps1 = con.prepareStatement(
                    "insert ignore into books values(?,?,?,?,?)");

            ps1.setInt(1, 101);
            ps1.setString(2, "Java Programming");
            ps1.setString(3, "James Gosling");
            ps1.setString(4, "Programming");
            ps1.setInt(5, 10);
            ps1.executeUpdate();

            ps1.setInt(1, 102);
            ps1.setString(2, "Database Systems");
            ps1.setString(3, "Elmasri");
            ps1.setString(4, "Database");
            ps1.setInt(5, 8);
            ps1.executeUpdate();

            ps1.setInt(1, 103);
            ps1.setString(2, "Python Basics");
            ps1.setString(3, "Guido");
            ps1.setString(4, "Programming");
            ps1.setInt(5, 15);
            ps1.executeUpdate();

            ps1.setInt(1, 104);
            ps1.setString(2, "Advanced Java");
            ps1.setString(3, "James Gosling");
            ps1.setString(4, "Programming");
            ps1.setInt(5, 5);
            ps1.executeUpdate();

            ArrayList<Book> books = new ArrayList<>();
            HashSet<String> authors = new HashSet<>();

            PreparedStatement ps2 = con.prepareStatement(
                    "select * from books");

            ResultSet rs = ps2.executeQuery();

            while (rs.next()) {
                Book b = new Book(
                        rs.getInt("book_id"),
                        rs.getString("book_name"),
                        rs.getString("author"),
                        rs.getString("category"),
                        rs.getInt("available_copies"));

                books.add(b);
                authors.add(b.getAuthor());
            }

            System.out.println("All Books:");
            for (Book b : books) {
                System.out.println(b);
            }

            System.out.println("\nUnique Authors:");
            for (String author : authors) {
                System.out.println(author);
            }

            int searchId = 102;
            System.out.println("\nSearch Book:");

            for (Book b : books) {
                if (b.getBookId() == searchId) {
                    System.out.println(b);
                }
            }

            System.out.println("\nProgramming Books:");
            for (Book b : books) {
                if (b.getCategory().equalsIgnoreCase("Programming")) {
                    System.out.println(b);
                }
            }

            PreparedStatement ps3 = con.prepareStatement(
                    "update books set available_copies=? where book_id=?");

            ps3.setInt(1, 20);
            ps3.setInt(2, 103);
            ps3.executeUpdate();

            for (Book b : books) {
                if (b.getBookId() == 103) {
                    b.setAvailableCopies(20);
                }
            }

            PreparedStatement ps4 = con.prepareStatement(
                    "delete from books where book_id=?");

            ps4.setInt(1, 104);

            int rows = ps4.executeUpdate();

            if (rows > 0) {
                books.removeIf(b -> b.getBookId() == 104);
            }

            System.out.println("\nFinal Book List:");
            for (Book b : books) {
                System.out.println(b);
            }

            System.out.println("\nUnique Authors:");
            for (String author : authors) {
                System.out.println(author);
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}