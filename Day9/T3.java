package Day9;

import java.util.Scanner;

public class T3 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side of square: ");
        double side = sc.nextDouble();

        double perimeter = 4 * side;

        System.out.println("Perimeter of Square = " + perimeter);

        sc.close();
    }
}
