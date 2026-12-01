package Day8.task1;



import java.util.Scanner;

public class D8T2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Positive or Negative");

        System.out.println("Enter a number:");
        int a = sc.nextInt();

        if (a > 0) {
            System.out.println("Positive Number");
        } else if (a < 0) {
            System.out.println("Negative Number");
        } else {
            System.out.println("Zero");
        }


        System.out.println("\n2. Even or Odd");

        System.out.println("Enter a number:");
        int b = sc.nextInt();

        if (b % 2 == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }


        System.out.println("\n3. Largest of Two Numbers");

        System.out.println("Enter two numbers:");
        int c = sc.nextInt();
        int d = sc.nextInt();

        if (c > d) {
            System.out.println(c + " is Largest");
        } else if (d > c) {
            System.out.println(d + " is Largest");
        } else {
            System.out.println("Both are Equal");
        }


        System.out.println("\n4. Largest of Three Numbers");

        System.out.println("Enter three numbers:");
        int e = sc.nextInt();
        int f = sc.nextInt();
        int g = sc.nextInt();

        if (e >= f && e >= g) {
            System.out.println(e + " is Largest");
        } else if (f >= e && f >= g) {
            System.out.println(f + " is Largest");
        } else {
            System.out.println(g + " is Largest");
        }


        System.out.println("\n5. Voting Eligibility");

        System.out.println("Enter your age:");
        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println("Eligible to Vote");
        } else {
            System.out.println("Not Eligible to Vote");
        }


        System.out.println("\n6. Leap Year");

        System.out.println("Enter a year:");
        int year = sc.nextInt();

        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("Leap Year");
        } else {
            System.out.println("Not a Leap Year");
        }


        System.out.println("\n7. Vowel or Consonant");

        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);

        if (ch >= 'A' && ch <= 'Z') {
            ch = (char) (ch + 32);
        }

        if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println("Vowel");
            } else {
                System.out.println("Consonant");
            }
        } else {
            System.out.println("Not an Alphabet");
        }


        System.out.println("\n8. Pass or Fail");

        System.out.println("Enter your marks:");
        int marks = sc.nextInt();

        if (marks >= 35) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }


        System.out.println("\n9. Student Grades");

        System.out.println("Enter your marks:");
        int m = sc.nextInt();

        if (m >= 90 && m <= 100) {
            System.out.println("Grade A");
        } else if (m >= 75 && m < 90) {
            System.out.println("Grade B");
        } else if (m >= 60 && m < 75) {
            System.out.println("Grade C");
        } else if (m >= 35 && m < 60) {
            System.out.println("Grade D");
        } else if (m >= 0 && m < 35) {
            System.out.println("Fail");
        } else {
            System.out.println("Invalid Marks");
        }


        System.out.println("\n10. Divisible by Both 5 and 11");

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        if (n % 5 == 0 && n % 11 == 0) {
            System.out.println("Divisible by Both 5 and 11");
        } else {
            System.out.println("Not Divisible by Both 5 and 11");
        }

        sc.close();
    }
}
