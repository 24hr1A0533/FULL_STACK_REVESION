package Day12;

class EmployeeBonus {

    // Salary + Performance Rating
    double calculateBonus(double salary, double rating) {
        return salary * (rating / 100);
    }

    // Salary + Years of Experience
    double calculateBonus(double salary, int experience) {
        return salary * (experience * 0.02);
    }

    // Salary + Rating + Experience
    double calculateBonus(double salary, double rating, int experience) {
        return (salary * (rating / 100)) + (salary * experience * 0.02);
    }
}

public class D12T18 {
    public static void main(String[] args) {

        EmployeeBonus obj = new EmployeeBonus();

        System.out.println("Bonus based on Rating: ₹" +
                obj.calculateBonus(50000, 10));

        System.out.println("Bonus based on Experience: ₹" +
                obj.calculateBonus(50000, 5));

        System.out.println("Bonus based on Rating and Experience: ₹" +
                obj.calculateBonus(50000, 10, 5));
    }
}