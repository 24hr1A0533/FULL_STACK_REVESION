package Day8.task1;




import java.util.Scanner;

public class D8T5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Palindrome Number");

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int temp = n;
        int reverse = 0;

        while (temp > 0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp = temp / 10;
        }

        if (n >= 0 && n == reverse) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not a Palindrome Number");
        }


        System.out.println("\n2. Armstrong Number");

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        int tempNum = num;
        int count = 0;
        int sum = 0;

        int copy = num;

        if (copy == 0) {
            count = 1;
        }

        while (copy > 0) {
            count++;
            copy = copy / 10;
        }

        while (tempNum > 0) {
            int digit = tempNum % 10;
            sum = sum + (int) Math.pow(digit, count);
            tempNum = tempNum / 10;
        }

        if (num >= 0 && num == sum) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }


        System.out.println("\n3. Prime Number");

        System.out.println("Enter a number:");
        int prime = sc.nextInt();

        boolean isPrime = true;

        if (prime <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i <= prime / i; i++) {
                if (prime % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not a Prime Number");
        }


        System.out.println("\n4. Prime Numbers from 1 to 100");

        for (int i = 2; i <= 100; i++) {
            boolean flag = true;

            for (int j = 2; j <= i / j; j++) {
                if (i % j == 0) {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                System.out.print(i + " ");
            }
        }


        System.out.println("\n\n5. Factors of a Number");

        System.out.println("Enter a number:");
        int factor = sc.nextInt();

        if (factor == 0) {
            System.out.println("Every non-zero integer is a factor of 0");
        } else {
            for (int i = 1; i <= Math.abs(factor); i++) {
                if (factor % i == 0) {
                    System.out.print(i + " ");
                }
            }
        }


        System.out.println("\n\n6. GCD of Two Numbers");

        System.out.println("Enter two numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int x = Math.abs(a);
        int y = Math.abs(b);

        while (y != 0) {
            int rem = x % y;
            x = y;
            y = rem;
        }

        System.out.println("GCD: " + x);


        System.out.println("\n7. LCM of Two Numbers");

        System.out.println("Enter two numbers:");
        int c = sc.nextInt();
        int d = sc.nextInt();

        int p = Math.abs(c);
        int q = Math.abs(d);

        int m = p;
        int k = q;

        while (k != 0) {
            int rem = m % k;
            m = k;
            k = rem;
        }

        if (p == 0 || q == 0) {
            System.out.println("LCM: 0");
        } else {
            long lcm = ((long) p / m) * q;
            System.out.println("LCM: " + lcm);
        }


        System.out.println("\n8. Fibonacci Series");

        System.out.println("Enter number of terms:");
        int terms = sc.nextInt();

        int first = 0;
        int second = 1;

        for (int i = 1; i <= terms; i++) {
            System.out.print(first + " ");

            int next = first + second;
            first = second;
            second = next;
        }


        System.out.println("\n\n9. Perfect Number");

        System.out.println("Enter a number:");
        int perfect = sc.nextInt();

        int perfectSum = 0;

        for (int i = 1; i <= perfect / 2; i++) {
            if (perfect > 0 && perfect % i == 0) {
                perfectSum = perfectSum + i;
            }
        }

        if (perfect > 0 && perfectSum == perfect) {
            System.out.println("Perfect Number");
        } else {
            System.out.println("Not a Perfect Number");
        }


        System.out.println("\n10. Strong Number");

        System.out.println("Enter a number:");
        int strong = sc.nextInt();

        int tempStrong = strong;
        int strongSum = 0;

        do {
            int digit = tempStrong % 10;
            int fact = 1;

            for (int i = 1; i <= digit; i++) {
                fact = fact * i;
            }

            strongSum = strongSum + fact;
            tempStrong = tempStrong / 10;

        } while (tempStrong > 0);

        if (strong >= 0 && strongSum == strong) {
            System.out.println("Strong Number");
        } else {
            System.out.println("Not a Strong Number");
        }

        sc.close();
    }
}
public class .java {
  
}
