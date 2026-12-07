package Day12;

class DeliveryEmployee {
    int employeeId;
    String name;
    double baseSalary;

    DeliveryEmployee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }

    void displayReport() {
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Name : " + name);
        System.out.println("Salary : ₹" + calculateSalary());
    }
}

class FullTimeDeliveryEmployee extends DeliveryEmployee {

    double allowance;

    FullTimeDeliveryEmployee(int employeeId, String name,
                             double baseSalary, double allowance) {
        super(employeeId, name, baseSalary);
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return baseSalary + allowance;
    }

    @Override
    void displayReport() {
        System.out.println("\n--- Full Time Employee ---");
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Name : " + name);
        System.out.println("Base Salary : ₹" + baseSalary);
        System.out.println("Allowance : ₹" + allowance);
        System.out.println("Total Salary : ₹" + calculateSalary());
    }
}

class PartTimeDeliveryEmployee extends DeliveryEmployee {

    int deliveries;
    double paymentPerDelivery;

    PartTimeDeliveryEmployee(int employeeId, String name,
                             double baseSalary,
                             int deliveries,
                             double paymentPerDelivery) {
        super(employeeId, name, baseSalary);
        this.deliveries = deliveries;
        this.paymentPerDelivery = paymentPerDelivery;
    }

    @Override
    double calculateSalary() {
        return deliveries * paymentPerDelivery;
    }

    @Override
    void displayReport() {
        System.out.println("\n--- Part Time Employee ---");
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Name : " + name);
        System.out.println("Deliveries : " + deliveries);
        System.out.println("Payment Per Delivery : ₹" + paymentPerDelivery);
        System.out.println("Total Salary : ₹" + calculateSalary());
    }
}

public class D12T16 {
    public static void main(String[] args) {

        DeliveryEmployee e1 =
                new FullTimeDeliveryEmployee(101, "Kishu",
                        20000, 5000);

        DeliveryEmployee e2 =
                new PartTimeDeliveryEmployee(102, "Honey",
                        0, 150, 50);

        e1.displayReport();
        e2.displayReport();
    }
}