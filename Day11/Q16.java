package Day11;

import java.util.Scanner;

public class Q16 {
  public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    int num=sc.nextInt();
    int digit=0;
    while(num>0){
      digit++;
      num=num/10;
    }
    System.out.println("total count:"+digit);
  }
  
}
