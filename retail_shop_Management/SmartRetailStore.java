import java.sql.*;
import java.util.*;

public class SmartRetailStore {
    static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            DB.initialize();
            while (true) {
                System.out.println("\n===== SMART RETAIL STORE MANAGEMENT SYSTEM =====");
                System.out.println("1. Product Management");
                System.out.println("2. Customer Management");
                System.out.println("3. Shopping Cart and Billing");
                System.out.println("4. Inventory Management");
                System.out.println("5. Sales History");
                System.out.println("6. Business Reports");
                System.out.println("0. Exit");
                int choice = readInt("Choice: ");
                switch (choice) {
                    case 1 -> productMenu();
                    case 2 -> customerMenu();
                    case 3 -> checkout();
                    case 4 -> inventoryMenu();
                    case 5 -> salesMenu();
                    case 6 -> reportsMenu();
                    case 0 -> { System.out.println("Goodbye."); return; }
                    default -> System.out.println("Invalid choice.");
                }
            }
        } catch (Exception e) {
            System.out.println("Application error: " + e.getMessage());
        }
    }

    static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid amount.");
            }
        }
    }

    static String read(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static void productMenu() throws SQLException {
        while (true) {
            System.out.println("\n--- PRODUCT MANAGEMENT ---");
            System.out.println("1. Add product  2. View all  3. Search by ID");
            System.out.println("4. Search category  5. Update price  6. Update stock");
            System.out.println("7. Delete  8. Low stock  9. Sort by price");
            System.out.println("10. Unique categories  0. Back");
            int c = readInt("Choice: ");
            if (c == 0) return;

            switch (c) {
                case 1 -> {
                    String name = read("Name: ");
                    String category = read("Category: ");
                    double price = readDouble("Price: ");
                    int stock = readInt("Stock: ");
                    String supplier = read("Supplier: ");
                    if (price <= 0 || stock < 0) {
                        System.out.println("Price must be positive and stock cannot be negative.");
                        break;
                    }
                    try (Connection con = DB.get();
                         PreparedStatement ps = con.prepareStatement(
                                 "INSERT INTO products(product_name,category,price,stock_quantity,supplier) VALUES(?,?,?,?,?)")) {
                        ps.setString(1, name);
                        ps.setString(2, category);
                        ps.setDouble(3, price);
                        ps.setInt(4, stock);
                        ps.setString(5, supplier);
                        ps.executeUpdate();
                        System.out.println("Product added.");
                    }
                }
                case 2 -> showProducts(ProductDAO.all());
                case 3 -> {
                    Product p = ProductDAO.find(readInt("Product ID: "));
                    System.out.println(p == null ? "Not found." : p);
                }
                case 4 -> showProducts(ProductDAO.byCategory(read("Category: ")));
                case 5 -> ProductDAO.updatePrice(readInt("Product ID: "), readDouble("New price: "));
                case 6 -> ProductDAO.setStock(readInt("Product ID: "), readInt("New stock: "));
                case 7 -> ProductDAO.delete(readInt("Product ID: "));
                case 8 -> showProducts(ProductDAO.lowStock());
                case 9 -> showProducts(ProductDAO.sortedByPrice());
                case 10 -> System.out.println(ProductDAO.categories());
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void customerMenu() throws SQLException {
        while (true) {
            System.out.println("\n--- CUSTOMER MANAGEMENT ---");
            System.out.println("1. Register  2. View all  3. Search ID  4. Search phone");
            System.out.println("5. Update  6. Delete  7. Search city  8. Count  0. Back");
            int c = readInt("Choice: ");
            if (c == 0) return;
            switch (c) {
                case 1 -> {
                    try (Connection con = DB.get();
                         PreparedStatement ps = con.prepareStatement(
                                 "INSERT INTO customers(customer_name,phone,email,city) VALUES(?,?,?,?)")) {
                        ps.setString(1, read("Name: "));
                        ps.setString(2, read("Phone: "));
                        ps.setString(3, read("Email: "));
                        ps.setString(4, read("City: "));
                        ps.executeUpdate();
                        System.out.println("Customer registered.");
                    }
                }
                case 2 -> CustomerDAO.view("SELECT * FROM customers");
                case 3 -> CustomerDAO.view("SELECT * FROM customers WHERE customer_id=" + readInt("ID: "));
                case 4 -> CustomerDAO.view("SELECT * FROM customers WHERE phone='" + read("Phone: ").replace("'", "''") + "'");
                case 5 -> {
                    int id = readInt("Customer ID: ");
                    try (Connection con = DB.get();
                         PreparedStatement ps = con.prepareStatement(
                                 "UPDATE customers SET customer_name=?,phone=?,email=?,city=? WHERE customer_id=?")) {
                        ps.setString(1, read("Name: "));
                        ps.setString(2, read("Phone: "));
                        ps.setString(3, read("Email: "));
                        ps.setString(4, read("City: "));
                        ps.setInt(5, id);
                        System.out.println(ps.executeUpdate() > 0 ? "Updated." : "Customer not found.");
                    }
                }
                case 6 -> {
                    try (Connection con = DB.get();
                         PreparedStatement ps = con.prepareStatement("DELETE FROM customers WHERE customer_id=?")) {
                        ps.setInt(1, readInt("Customer ID: "));
                        System.out.println(ps.executeUpdate() > 0 ? "Deleted." : "Customer not found.");
                    } catch (SQLException e) {
                        System.out.println("Cannot delete a customer with sales records.");
                    }
                }
                case 7 -> CustomerDAO.view("SELECT * FROM customers WHERE city='" + read("City: ").replace("'", "''") + "'");
                case 8 -> {
                    try (Connection con = DB.get(); Statement st = con.createStatement();
                         ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM customers")) {
                        rs.next();
                        System.out.println("Customers: " + rs.getInt(1));
                    }
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void checkout() throws SQLException {
        int customerId = readInt("Customer ID: ");
        Customer customer = CustomerDAO.find(customerId);
        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        ShoppingCart cart = new ShoppingCart();
        while (true) {
            showProducts(ProductDAO.all());
            int productId = readInt("Product ID (0 to finish): ");
            if (productId == 0) break;
            Product p = ProductDAO.find(productId);
            if (p == null) {
                System.out.println("Product not found.");
                continue;
            }
            int quantity = readInt("Quantity: ");
            if (quantity <= 0 || quantity > p.stock) {
                System.out.println("Invalid quantity or insufficient stock.");
                continue;
            }
            cart.add(p, quantity);
        }

        if (cart.items.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        cart.display();
        System.out.println("Payment: 1. Cash  2. UPI  3. Card");
        int mode = readInt("Choice: ");
        Payment payment = switch (mode) {
            case 1 -> new CashPayment();
            case 2 -> new UpiPayment();
            case 3 -> new CardPayment();
            default -> null;
        };
        if (payment == null) {
            System.out.println("Invalid payment mode.");
            return;
        }

        payment.processPayment(cart.total());

        try (Connection con = DB.get()) {
            con.setAutoCommit(false);
            try {
                int saleId;
                try (PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO sales(customer_id,sale_date,total_amount,payment_mode) VALUES(?,CURDATE(),?,?)",
                        Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, customerId);
                    ps.setDouble(2, cart.total());
                    ps.setString(3, payment.mode());
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        keys.next();
                        saleId = keys.getInt(1);
                    }
                }

                for (CartItem item : cart.items) {
                    try (PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO sale_items(sale_id,product_id,quantity,price,subtotal) VALUES(?,?,?,?,?)")) {
                        ps.setInt(1, saleId);
                        ps.setInt(2, item.product.id);
                        ps.setInt(3, item.quantity);
                        ps.setDouble(4, item.product.price);
                        ps.setDouble(5, item.subtotal());
                        ps.executeUpdate();
                    }

                    try (PreparedStatement ps = con.prepareStatement(
                            "UPDATE products SET stock_quantity=stock_quantity-? WHERE product_id=? AND stock_quantity>=?")) {
                        ps.setInt(1, item.quantity);
                        ps.setInt(2, item.product.id);
                        ps.setInt(3, item.quantity);
                        if (ps.executeUpdate() == 0) throw new SQLException("Stock changed; checkout cancelled.");
                    }

                    try (PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO stock_history(product_id,change_type,quantity,change_date) VALUES(?,'SALE',?,CURDATE())")) {
                        ps.setInt(1, item.product.id);
                        ps.setInt(2, item.quantity);
                        ps.executeUpdate();
                    }
                }

                con.commit();
                System.out.println("\n========== RECEIPT ==========");
                System.out.println("Sale ID: " + saleId);
                System.out.println("Customer: " + customer.name);
                cart.display();
                System.out.println("Payment: " + payment.mode());
                System.out.println("Thank you for shopping.");
            } catch (Exception e) {
                con.rollback();
                System.out.println("Checkout failed; transaction rolled back: " + e.getMessage());
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    static void inventoryMenu() throws SQLException {
        while (true) {
            System.out.println("\n--- INVENTORY MANAGEMENT ---");
            System.out.println("1. Stock in  2. Low stock  3. Stock TreeMap  4. Stock history  0. Back");
            int c = readInt("Choice: ");
            if (c == 0) return;
            switch (c) {
                case 1 -> {
                    int id = readInt("Product ID: ");
                    int qty = readInt("Quantity to add: ");
                    if (qty <= 0) {
                        System.out.println("Quantity must be positive.");
                        break;
                    }
                    try (Connection con = DB.get()) {
                        con.setAutoCommit(false);
                        try (PreparedStatement ps = con.prepareStatement(
                                "UPDATE products SET stock_quantity=stock_quantity+? WHERE product_id=?")) {
                            ps.setInt(1, qty);
                            ps.setInt(2, id);
                            if (ps.executeUpdate() == 0) throw new SQLException("Product not found.");
                        }
                        try (PreparedStatement ps = con.prepareStatement(
                                "INSERT INTO stock_history(product_id,change_type,quantity,change_date) VALUES(?,'STOCK_IN',?,CURDATE())")) {
                            ps.setInt(1, id);
                            ps.setInt(2, qty);
                            ps.executeUpdate();
                        }
                        con.commit();
                        System.out.println("Stock updated.");
                    }
                }
                case 2 -> showProducts(ProductDAO.lowStock());
                case 3 -> System.out.println(ProductDAO.stockMap());
                case 4 -> {
                    try (Connection con = DB.get(); Statement st = con.createStatement();
                         ResultSet rs = st.executeQuery("SELECT * FROM stock_history ORDER BY history_id DESC")) {
                        while (rs.next())
                            System.out.printf("%d | Product %d | %s | %d | %s%n",
                                    rs.getInt("history_id"), rs.getInt("product_id"),
                                    rs.getString("change_type"), rs.getInt("quantity"),
                                    rs.getDate("change_date"));
                    }
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void salesMenu() throws SQLException {
        while (true) {
            System.out.println("\n--- SALES HISTORY ---");
            System.out.println("1. All sales  2. Search sale ID  3. Customer purchase history");
            System.out.println("4. Sale items  5. Payment mode  6. Revenue  7. Average sale");
            System.out.println("8. Highest sale  9. Count  10. Recent sales  0. Back");
            int c = readInt("Choice: ");
            if (c == 0) return;
            switch (c) {
                case 1 -> SalesDAO.view("SELECT * FROM sales ORDER BY sale_id");
                case 2 -> SalesDAO.view("SELECT * FROM sales WHERE sale_id=" + readInt("Sale ID: "));
                case 3 -> SalesDAO.view("SELECT * FROM sales WHERE customer_id=" + readInt("Customer ID: "));
                case 4 -> SalesDAO.view("SELECT * FROM sale_items WHERE sale_id=" + readInt("Sale ID: "));
                case 5 -> SalesDAO.view("SELECT * FROM sales WHERE payment_mode='" + read("Mode: ").replace("'", "''") + "'");
                case 6 -> SalesDAO.view("SELECT SUM(total_amount) AS revenue FROM sales");
                case 7 -> SalesDAO.view("SELECT AVG(total_amount) AS average_sale FROM sales");
                case 8 -> SalesDAO.view("SELECT * FROM sales ORDER BY total_amount DESC LIMIT 1");
                case 9 -> SalesDAO.view("SELECT COUNT(*) AS transactions FROM sales");
                case 10 -> SalesDAO.view("SELECT * FROM sales ORDER BY sale_id DESC LIMIT 10");
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void reportsMenu() throws SQLException {
        while (true) {
            System.out.println("\n--- BUSINESS REPORTS ---");
            System.out.println("1. Inventory  2. Category report  3. Revenue");
            System.out.println("4. Product sales  5. Payment report  6. Best sellers");
            System.out.println("7. Customer purchase history  8. Recent transactions  0. Back");
            int c = readInt("Choice: ");
            if (c == 0) return;
            switch (c) {
                case 1 -> showProducts(ProductDAO.all());
                case 2 -> System.out.println(ProductDAO.categories());
                case 3 -> SalesDAO.view("SELECT SUM(total_amount) AS total_revenue FROM sales");
                case 4 -> SalesDAO.view("SELECT p.product_name,SUM(si.quantity) AS quantity_sold FROM products p JOIN sale_items si ON p.product_id=si.product_id GROUP BY p.product_id,p.product_name");
                case 5 -> SalesDAO.view("SELECT payment_mode,SUM(total_amount) AS total FROM sales GROUP BY payment_mode");
                case 6 -> SalesDAO.view("SELECT p.product_name,SUM(si.quantity) AS sold FROM products p JOIN sale_items si ON p.product_id=si.product_id GROUP BY p.product_id,p.product_name ORDER BY sold DESC");
                case 7 -> SalesDAO.view("SELECT c.customer_name,s.sale_id,s.sale_date,s.total_amount FROM customers c JOIN sales s ON c.customer_id=s.customer_id ORDER BY c.customer_name");
                case 8 -> SalesDAO.view("SELECT * FROM sales ORDER BY sale_id DESC LIMIT 10");
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void showProducts(List<Product> products) {
        for (Product p : products) System.out.println(p);
    }

    static class DB {
        static final String URL = "jdbc:mysql://localhost:3030/retail_store";
        static final String USER = "root";
        static final String PASSWORD = "password@123";

        static Connection get() throws SQLException {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        }

        static void initialize() throws SQLException {
            try (Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3030/?serverTimezone=UTC", USER, PASSWORD);
                 Statement st = con.createStatement()) {
                st.executeUpdate("CREATE DATABASE IF NOT EXISTS retail_store");
            }

            try (Connection con = get(); Statement st = con.createStatement()) {
                st.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS products(
                        product_id INT PRIMARY KEY AUTO_INCREMENT,
                        product_name VARCHAR(100) NOT NULL,
                        category VARCHAR(50) NOT NULL,
                        price DOUBLE NOT NULL CHECK(price>0),
                        stock_quantity INT NOT NULL DEFAULT 0 CHECK(stock_quantity>=0),
                        supplier VARCHAR(100)
                    )
                    """);
                st.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS customers(
                        customer_id INT PRIMARY KEY AUTO_INCREMENT,
                        customer_name VARCHAR(100) NOT NULL,
                        phone VARCHAR(15) NOT NULL UNIQUE,
                        email VARCHAR(100),
                        city VARCHAR(50)
                    )
                    """);
                st.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS sales(
                        sale_id INT PRIMARY KEY AUTO_INCREMENT,
                        customer_id INT NOT NULL,
                        sale_date DATE NOT NULL,
                        total_amount DOUBLE NOT NULL CHECK(total_amount>=0),
                        payment_mode VARCHAR(30) NOT NULL,
                        FOREIGN KEY(customer_id) REFERENCES customers(customer_id)
                    )
                    """);
                st.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS sale_items(
                        sale_item_id INT PRIMARY KEY AUTO_INCREMENT,
                        sale_id INT NOT NULL,
                        product_id INT NOT NULL,
                        quantity INT NOT NULL CHECK(quantity>0),
                        price DOUBLE NOT NULL CHECK(price>0),
                        subtotal DOUBLE NOT NULL CHECK(subtotal>=0),
                        FOREIGN KEY(sale_id) REFERENCES sales(sale_id),
                        FOREIGN KEY(product_id) REFERENCES products(product_id)
                    )
                    """);
                st.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS stock_history(
                        history_id INT PRIMARY KEY AUTO_INCREMENT,
                        product_id INT NOT NULL,
                        change_type VARCHAR(30) NOT NULL,
                        quantity INT NOT NULL,
                        change_date DATE NOT NULL,
                        FOREIGN KEY(product_id) REFERENCES products(product_id)
                    )
                    """);
            }
        }
    }

    static class Product {
        int id, stock;
        String name, category, supplier;
        double price;

        Product(int id, String name, String category, double price, int stock, String supplier) {
            this.id = id;
            this.name = name;
            this.category = category;
            this.price = price;
            this.stock = stock;
            this.supplier = supplier;
        }

        public String toString() {
            return id + " | " + name + " | " + category + " | ₹" + price + " | Stock: " + stock;
        }
    }

    static class Customer {
        int id;
        String name, phone, email, city;
        Customer(int id, String name, String phone, String email, String city) {
            this.id = id; this.name = name; this.phone = phone; this.email = email; this.city = city;
        }
    }

    static class ProductDAO {
        static List<Product> all() throws SQLException {
            ArrayList<Product> list = new ArrayList<>();
            try (Connection con = DB.get(); Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM products")) {
                while (rs.next()) list.add(map(rs));
            }
            return list;
        }

        static Product map(ResultSet rs) throws SQLException {
            return new Product(rs.getInt("product_id"), rs.getString("product_name"),
                    rs.getString("category"), rs.getDouble("price"),
                    rs.getInt("stock_quantity"), rs.getString("supplier"));
        }

        static Product find(int id) throws SQLException {
            try (Connection con = DB.get();
                 PreparedStatement ps = con.prepareStatement("SELECT * FROM products WHERE product_id=?")) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? map(rs) : null;
                }
            }
        }

        static List<Product> byCategory(String category) throws SQLException {
            ArrayList<Product> list = new ArrayList<>();
            try (Connection con = DB.get();
                 PreparedStatement ps = con.prepareStatement("SELECT * FROM products WHERE category=?")) {
                ps.setString(1, category);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) list.add(map(rs));
                }
            }
            return list;
        }

        static List<Product> lowStock() throws SQLException {
            ArrayList<Product> list = new ArrayList<>();
            try (Connection con = DB.get(); Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM products WHERE stock_quantity<10")) {
                while (rs.next()) list.add(map(rs));
            }
            return list;
        }

        static List<Product> sortedByPrice() throws SQLException {
            TreeSet<Double> prices = new TreeSet<>();
            HashMap<Integer, Product> byId = new HashMap<>();
            for (Product p : all()) {
                prices.add(p.price);
                byId.put(p.id, p);
            }
            ArrayList<Product> result = new ArrayList<>(byId.values());
            result.sort(Comparator.comparingDouble(p -> p.price));
            return result;
        }

        static Set<String> categories() throws SQLException {
            HashSet<String> set = new HashSet<>();
            for (Product p : all()) set.add(p.category);
            return set;
        }

        static Map<Integer, Integer> stockMap() throws SQLException {
            TreeMap<Integer, Integer> map = new TreeMap<>();
            for (Product p : all()) map.put(p.id, p.stock);
            return map;
        }

        static void updatePrice(int id, double price) throws SQLException {
            if (price <= 0) { System.out.println("Price must be positive."); return; }
            try (Connection con = DB.get();
                 PreparedStatement ps = con.prepareStatement("UPDATE products SET price=? WHERE product_id=?")) {
                ps.setDouble(1, price); ps.setInt(2, id);
                System.out.println(ps.executeUpdate() > 0 ? "Price updated." : "Product not found.");
            }
        }

        static void setStock(int id, int stock) throws SQLException {
            if (stock < 0) { System.out.println("Stock cannot be negative."); return; }
            try (Connection con = DB.get();
                 PreparedStatement ps = con.prepareStatement("UPDATE products SET stock_quantity=? WHERE product_id=?")) {
                ps.setInt(1, stock); ps.setInt(2, id);
                System.out.println(ps.executeUpdate() > 0 ? "Stock updated." : "Product not found.");
            }
        }

        static void delete(int id) throws SQLException {
            try (Connection con = DB.get();
                 PreparedStatement ps = con.prepareStatement("DELETE FROM products WHERE product_id=?")) {
                ps.setInt(1, id);
                System.out.println(ps.executeUpdate() > 0 ? "Deleted." : "Product not found.");
            } catch (SQLException e) {
                System.out.println("Cannot delete a product referenced by sales.");
            }
        }
    }

    static class CustomerDAO {
        static Customer find(int id) throws SQLException {
            try (Connection con = DB.get();
                 PreparedStatement ps = con.prepareStatement("SELECT * FROM customers WHERE customer_id=?")) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? new Customer(rs.getInt("customer_id"), rs.getString("customer_name"),
                            rs.getString("phone"), rs.getString("email"), rs.getString("city")) : null;
                }
            }
        }

        static void view(String sql) throws SQLException {
            try (Connection con = DB.get(); Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {
                ResultSetMetaData md = rs.getMetaData();
                int n = md.getColumnCount();
                while (rs.next()) {
                    for (int i = 1; i <= n; i++) System.out.print(md.getColumnLabel(i) + ": " + rs.getString(i) + " | ");
                    System.out.println();
                }
            }
        }
    }

    static class SalesDAO {
        static void view(String sql) throws SQLException {
            try (Connection con = DB.get(); Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {
                ResultSetMetaData md = rs.getMetaData();
                int n = md.getColumnCount();
                while (rs.next()) {
                    for (int i = 1; i <= n; i++) System.out.print(md.getColumnLabel(i) + ": " + rs.getString(i) + " | ");
                    System.out.println();
                }
            }
        }
    }

    static class CartItem {
        Product product;
        int quantity;
        CartItem(Product product, int quantity) { this.product = product; this.quantity = quantity; }
        double subtotal() { return product.price * quantity; }
    }

    static class ShoppingCart {
        LinkedList<CartItem> items = new LinkedList<>();

        void add(Product product, int quantity) {
            for (CartItem item : items) {
                if (item.product.id == product.id) {
                    item.quantity += quantity;
                    return;
                }
            }
            items.add(new CartItem(product, quantity));
        }

        double total() {
            double total = 0;
            for (CartItem item : items) total += item.subtotal();
            return total;
        }

        void display() {
            System.out.println("\n--- CART ---");
            for (CartItem item : items)
                System.out.println(item.product.name + " x " + item.quantity + " = ₹" + item.subtotal());
            System.out.println("Total: ₹" + total());
        }
    }

    static abstract class Payment {
        abstract void processPayment(double amount);
        abstract String mode();
    }

    static class CashPayment extends Payment {
        void processPayment(double amount) { System.out.println("Cash payment received: ₹" + amount); }
        String mode() { return "Cash"; }
    }

    static class UpiPayment extends Payment {
        void processPayment(double amount) { System.out.println("UPI payment simulated: ₹" + amount); }
        String mode() { return "UPI"; }
    }

    static class CardPayment extends Payment {
        void processPayment(double amount) { System.out.println("Card payment simulated: ₹" + amount); }
        String mode() { return "Card"; }
    }
}