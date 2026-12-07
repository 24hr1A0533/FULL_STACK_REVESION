package Day12;

abstract class Insurance {

    private String policyNumber;
    private String holderName;

    Insurance(String policyNumber, String holderName) {
        this.policyNumber = policyNumber;
        this.holderName = holderName;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    abstract double calculatePremium();

    void displayReport() {
        System.out.println("Policy Number : " + policyNumber);
        System.out.println("Holder Name   : " + holderName);
        System.out.println("Premium       : ₹" + calculatePremium());
    }
}

class CarInsurance extends Insurance {

    private double carValue;

    CarInsurance(String policyNumber, String holderName, double carValue) {
        super(policyNumber, holderName);
        this.carValue = carValue;
    }

    @Override
    double calculatePremium() {
        return carValue * 0.05;
    }
}

class BikeInsurance extends Insurance {

    private double bikeValue;

    BikeInsurance(String policyNumber, String holderName, double bikeValue) {
        super(policyNumber, holderName);
        this.bikeValue = bikeValue;
    }

    @Override
    double calculatePremium() {
        return bikeValue * 0.03;
    }
}

class HealthInsurance extends Insurance {

    private double coverageAmount;

    HealthInsurance(String policyNumber, String holderName, double coverageAmount) {
        super(policyNumber, holderName);
        this.coverageAmount = coverageAmount;
    }

    @Override
    double calculatePremium() {
        return coverageAmount * 0.02;
    }
}

public class D12T30 {

    public static void main(String[] args) {

        Insurance i1 =
                new CarInsurance("CAR101", "Kishu", 500000);

        Insurance i2 =
                new BikeInsurance("BIKE102", "Honey", 100000);

        Insurance i3 =
                new HealthInsurance("HEALTH103", "Ravi", 300000);

        System.out.println("---- Car Insurance ----");
        i1.displayReport();

        System.out.println("\n---- Bike Insurance ----");
        i2.displayReport();

        System.out.println("\n---- Health Insurance ----");
        i3.displayReport();
    }
}