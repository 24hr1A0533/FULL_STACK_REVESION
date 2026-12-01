package Day9;

import java.util.Scanner;

public class T10 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    double gst=sc.nextDouble();
    int price=sc.nextInt();
    double gstt=(price*gst)/100;

    System.out.println(gstt+price);
  }
  
}
