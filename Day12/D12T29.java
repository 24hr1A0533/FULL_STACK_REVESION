package Day12;

import java.util.ArrayList;

class MenuItem {
    private String itemName;
    private double price;

    MenuItem(String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }
}

class Customer {
    private int customerId;
    private String customerName;

    Customer(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }
}

class Order {
    private Customer customer;
    private ArrayList<MenuItem> items = new ArrayList<>();

    Order(Customer customer) {
        this.customer = customer;
    }

    void addItem(MenuItem item) {
        items.add(item);
    }

    double calculateBill() {
        double total = 0;

        for (MenuItem item : items) {
            total += item.getPrice();
        }

        if (total > 500) {
            total = total - (total * 0.10);
        }

        return total;
    }

    void displayOrder() {
        System.out.println("Customer: " + customer.getCustomerName());
        System.out.println("Ordered Items:");

        for (MenuItem item : items) {
            System.out.println(item.getItemName() + " - ₹" + item.getPrice());
        }

        System.out.println("Final Bill: ₹" + calculateBill());
    }
}

class Restaurant {
    void placeOrder(Order order) {
        System.out.println("Order Placed Successfully");
        order.displayOrder();
    }
}

public class D12T29 {
    public static void main(String[] args) {

        MenuItem m1 = new MenuItem("Pizza", 300);
        MenuItem m2 = new MenuItem("Burger", 150);
        MenuItem m3 = new MenuItem("Cold Drink", 100);

        Customer c1 = new Customer(101, "Kishu");

        Order order = new Order(c1);

        order.addItem(m1);
        order.addItem(m2);
        order.addItem(m3);

        Restaurant restaurant = new Restaurant();

        restaurant.placeOrder(order);
    }
}