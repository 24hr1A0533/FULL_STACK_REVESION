package Day12;

interface VehicleControl {

    void start();

    void stop();

    void accelerate();
}

class Car implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Car Started");
    }

    @Override
    public void stop() {
        System.out.println("Car Stopped");
    }

    @Override
    public void accelerate() {
        System.out.println("Car Accelerating");
    }
}

class Bike implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Bike Started");
    }

    @Override
    public void stop() {
        System.out.println("Bike Stopped");
    }

    @Override
    public void accelerate() {
        System.out.println("Bike Accelerating");
    }
}

class ElectricScooter implements VehicleControl {

    @Override
    public void start() {
        System.out.println("Electric Scooter Started");
    }

    @Override
    public void stop() {
        System.out.println("Electric Scooter Stopped");
    }

    @Override
    public void accelerate() {
        System.out.println("Electric Scooter Accelerating");
    }
}

public class D12T24 {

    public static void main(String[] args) {

        VehicleControl v1 = new Car();
        VehicleControl v2 = new Bike();
        VehicleControl v3 = new ElectricScooter();

        v1.start();
        v1.accelerate();
        v1.stop();

        System.out.println();

        v2.start();
        v2.accelerate();
        v2.stop();

        System.out.println();

        v3.start();
        v3.accelerate();
        v3.stop();
    }
}