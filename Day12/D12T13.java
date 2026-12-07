package Day12;

class Vehicle {
    String vehicleNumber;
    String brand;
    double rentalPricePerDay;

    Vehicle(String vehicleNumber, String brand, double rentalPricePerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentalPricePerDay = rentalPricePerDay;
    }
}

class Car extends Vehicle {
    int seats;

    Car(String vehicleNumber, String brand, double rentalPricePerDay, int seats) {
        super(vehicleNumber, brand, rentalPricePerDay);
        this.seats = seats;
    }

    void display() {
        System.out.println("\n--- Car Details ---");
        System.out.println("Vehicle No: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("Rental Charge: ₹" + rentalPricePerDay);
    }
}

class Bike extends Vehicle {
    String bikeType;

    Bike(String vehicleNumber, String brand, double rentalPricePerDay, String bikeType) {
        super(vehicleNumber, brand, rentalPricePerDay);
        this.bikeType = bikeType;
    }

    void display() {
        System.out.println("\n--- Bike Details ---");
        System.out.println("Vehicle No: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + bikeType);
        System.out.println("Rental Charge: ₹" + rentalPricePerDay);
    }
}

class Bus extends Vehicle {
    int capacity;

    Bus(String vehicleNumber, String brand, double rentalPricePerDay, int capacity) {
        super(vehicleNumber, brand, rentalPricePerDay);
        this.capacity = capacity;
    }

    void display() {
        System.out.println("\n--- Bus Details ---");
        System.out.println("Vehicle No: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Capacity: " + capacity);
        System.out.println("Rental Charge: ₹" + rentalPricePerDay);
    }
}

public class D12T13 {
    public static void main(String[] args) {

        Car c = new Car("TS09AB1234", "Hyundai", 2000, 5);
        Bike b = new Bike("TS10CD5678", "Yamaha", 500, "Sports");
        Bus bs = new Bus("TS11EF9999", "Volvo", 5000, 50);

        c.display();
        b.display();
        bs.display();
    }
}