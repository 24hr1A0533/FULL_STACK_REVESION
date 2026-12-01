package Day8.task1;



import java.util.Scanner;

public class D8T3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Calculator Using Switch");

        System.out.println("Enter two numbers:");
        double a = sc.nextDouble();
        double b = sc.nextDouble();

        System.out.println("Enter operator (+, -, *, /):");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+':
                System.out.println("Addition: " + (a + b));
                break;

            case '-':
                System.out.println("Subtraction: " + (a - b));
                break;

            case '*':
                System.out.println("Multiplication: " + (a * b));
                break;

            case '/':
                if (b != 0) {
                    System.out.println("Division: " + (a / b));
                } else {
                    System.out.println("Division is not possible");
                }
                break;

            default:
                System.out.println("Invalid Operator");
        }


        System.out.println("\n2. Day of the Week");

        System.out.println("Enter a number (1-7):");
        int day = sc.nextInt();

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
                break;

            default:
                System.out.println("Invalid Day");
        }


        System.out.println("\n3. Month Name");

        System.out.println("Enter a month number (1-12):");
        int month = sc.nextInt();

        switch (month) {
            case 1:
                System.out.println("January");
                break;

            case 2:
                System.out.println("February");
                break;

            case 3:
                System.out.println("March");
                break;

            case 4:
                System.out.println("April");
                break;

            case 5:
                System.out.println("May");
                break;

            case 6:
                System.out.println("June");
                break;

            case 7:
                System.out.println("July");
                break;

            case 8:
                System.out.println("August");
                break;

            case 9:
                System.out.println("September");
                break;

            case 10:
                System.out.println("October");
                break;

            case 11:
                System.out.println("November");
                break;

            case 12:
                System.out.println("December");
                break;

            default:
                System.out.println("Invalid Month");
        }


        System.out.println("\n4. Vowel Using Switch");

        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);

        switch (Character.toLowerCase(ch)) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("Vowel");
                break;

            default:
                if (Character.isLetter(ch)) {
                    System.out.println("Consonant");
                } else {
                    System.out.println("Not an Alphabet");
                }
        }


        System.out.println("\n5. Final Bill Based on Product Category");

        System.out.println("Enter product category:");
        System.out.println("1. Electronics");
        System.out.println("2. Clothing");
        System.out.println("3. Grocery");

        int category = sc.nextInt();

        System.out.println("Enter product price:");
        double price = sc.nextDouble();

        double discount = 0;

        switch (category) {
            case 1:
                discount = 10;
                break;

            case 2:
                discount = 20;
                break;

            case 3:
                discount = 5;
                break;

            default:
                System.out.println("Invalid Category");
        }

        if (category >= 1 && category <= 3) {
            double finalBill = price - (price * discount / 100);

            System.out.println("Discount: " + discount + "%");
            System.out.println("Final Bill: " + finalBill);
        }

        sc.close();
    }
}
