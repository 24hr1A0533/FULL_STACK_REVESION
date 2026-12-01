package Day8.task1;




import java.util.Scanner;

public class D8T1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Student Details");

        String name = "Kishore";
        int age = 19;
        String department = "CSE";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);


        System.out.println("\n2. Sum of Two Numbers");

        System.out.println("Enter two numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Sum: " + (a + b));


        System.out.println("\n3. Arithmetic Operations");

        System.out.println("Enter two numbers:");
        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();

        System.out.println("Addition: " + (num1 + num2));
        System.out.println("Subtraction: " + (num1 - num2));
        System.out.println("Multiplication: " + (num1 * num2));

        if (num2 != 0) {
            System.out.println("Division: " + (num1 / num2));
        } else {
            System.out.println("Division is not possible");
        }


        System.out.println("\n4. Area of Rectangle");

        System.out.println("Enter length and width:");
        double length = sc.nextDouble();
        double width = sc.nextDouble();

        double rectangle = length * width;

        System.out.println("Area of Rectangle: " + rectangle);


        System.out.println("\n5. Area of Circle");

        System.out.println("Enter radius:");
        double radius = sc.nextDouble();

        double circle = Math.PI * radius * radius;

        System.out.println("Area of Circle: " + circle);


        System.out.println("\n6. Celsius to Fahrenheit");

        System.out.println("Enter temperature in Celsius:");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("Temperature in Fahrenheit: " + fahrenheit);


        System.out.println("\n7. Swap Using Third Variable");

        System.out.println("Enter two numbers:");
        int x = sc.nextInt();
        int y = sc.nextInt();

        System.out.println("Before Swapping: " + x + " " + y);

        int temp = x;
        x = y;
        y = temp;

        System.out.println("After Swapping: " + x + " " + y);


        System.out.println("\n8. Swap Without Third Variable");

        System.out.println("Enter two numbers:");
        int p = sc.nextInt();
        int q = sc.nextInt();

        System.out.println("Before Swapping: " + p + " " + q);

        p = p + q;
        q = p - q;
        p = p - q;

        System.out.println("After Swapping: " + p + " " + q);


        System.out.println("\n9. Simple Interest");

        System.out.println("Enter Principal Amount:");
        double principal = sc.nextDouble();

        System.out.println("Enter Rate of Interest:");
        double rate = sc.nextDouble();

        System.out.println("Enter Time:");
        double time = sc.nextDouble();

        double si = (principal * rate * time) / 100;

        System.out.println("Simple Interest: " + si);


        System.out.println("\n10. Average of Five Numbers");

        System.out.println("Enter five numbers:");

        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();
        double n3 = sc.nextDouble();
        double n4 = sc.nextDouble();
        double n5 = sc.nextDouble();

        double average = (n1 + n2 + n3 + n4 + n5) / 5;

        System.out.println("Average: " + average);

        sc.close();
    }
}
