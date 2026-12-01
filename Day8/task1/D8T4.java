package Day8.task1;



import java.util.Scanner;

public class D8T4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Print Numbers from 1 to 100");

        for (int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
        }


        System.out.println("\n\n2. Even Numbers from 1 to 100");

        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }


        System.out.println("\n\n3. Odd Numbers from 1 to 100");

        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }


        System.out.println("\n\n4. Multiplication Table");

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " * " + i + " = " + (n * i));
        }


        System.out.println("\n5. Sum of Numbers from 1 to N");

        System.out.println("Enter N:");
        int num = sc.nextInt();

        int sum = 0;

        for (int i = 1; i <= num; i++) {
            sum = sum + i;
        }

        System.out.println("Sum: " + sum);


        System.out.println("\n6. Factorial of a Number");

        System.out.println("Enter a number:");
        int factNum = sc.nextInt();

        long fact = 1;

        if (factNum < 0) {
            System.out.println("Factorial is not defined for negative numbers");
        } else {
            for (int i = 1; i <= factNum; i++) {
                fact = fact * i;
            }

            System.out.println("Factorial: " + fact);
        }


        System.out.println("\n7. Reverse Order from 100 to 1");

        for (int i = 100; i >= 1; i--) {
            System.out.print(i + " ");
        }


        System.out.println("\n\n8. Count Number of Digits");

        System.out.println("Enter a number:");
        int number = sc.nextInt();

        int count = 0;
        int temp = Math.abs(number);

        if (temp == 0) {
            count = 1;
        } else {
            while (temp > 0) {
                count++;
                temp = temp / 10;
            }
        }

        System.out.println("Number of Digits: " + count);


        System.out.println("\n9. Sum of Digits");

        System.out.println("Enter a number:");
        int digitNum = sc.nextInt();

        int digitSum = 0;
        int tempNum = Math.abs(digitNum);

        while (tempNum > 0) {
            int digit = tempNum % 10;
            digitSum = digitSum + digit;
            tempNum = tempNum / 10;
        }

        System.out.println("Sum of Digits: " + digitSum);


        System.out.println("\n10. Reverse a Number");

        System.out.println("Enter a number:");
        int reverseNum = sc.nextInt();

        int reverse = 0;
        int tempReverse = Math.abs(reverseNum);

        while (tempReverse > 0) {
            int digit = tempReverse % 10;
            reverse = reverse * 10 + digit;
            tempReverse = tempReverse / 10;
        }

        if (reverseNum < 0) {
            reverse = -reverse;
        }

        System.out.println("Reverse Number: " + reverse);

        sc.close();
    }
}
