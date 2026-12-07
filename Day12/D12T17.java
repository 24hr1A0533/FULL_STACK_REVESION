package Day12;

class Calculator {


    int add(int a, int b) {
        return a + b;
    }

   
    int add(int a, int b, int c) {
        return a + b + c;
    }

   
    double add(double a, double b) {
        return a + b;
    }

    
    double add(int a, double b) {
        return a + b;
    }

    
    int multiply(int a, int b) {
        return a * b;
    }

 
    int multiply(int a, int b, int c) {
        return a * b * c;
    }

    double multiply(double a, double b) {
        return a * b;
    }
}

public class D12T17 {
    public static void main(String[] args) {

        Calculator cal = new Calculator();

        System.out.println("Add 2 Integers: " +
                cal.add(10, 20));

        System.out.println("Add 3 Integers: " +
                cal.add(10, 20, 30));

        System.out.println("Add 2 Doubles: " +
                cal.add(10.5, 20.5));

        System.out.println("Add Different Types: " +
                cal.add(10, 20.5));

        System.out.println("Multiply 2 Integers: " +
                cal.multiply(5, 4));

        System.out.println("Multiply 3 Integers: " +
                cal.multiply(2, 3, 4));

        System.out.println("Multiply 2 Doubles: " +
                cal.multiply(2.5, 4.0));
    }
}