package Day11;

import java.util.Scanner;

public class Q9 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    char ch=sc.nextLine().charAt(0);
    if(ch>='A'&&ch<='Z'){
      System.out.println("capital letter");
    }else if(ch>='a'&&ch<='z'){
      System.out.println("small letter");
    }else if(ch>='0'&&ch<='9'){
      System.out.println("digit");
    }else{
      System.out.println("special charater");
    }

  }
  
}
