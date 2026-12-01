package Day9;

import java.util.Scanner;

public class T12 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    char ch=sc.nextLine().charAt(0);

    if(ch>='A' && ch<='Z'){
      System.out.println("captical latter ");
    }else if(ch>='a' && ch<='z'){
      System.out.println("small latter");
    }else if(ch>='0' && ch<='9'){

      System.out.println("digit");
    }else{
      System.out.println("character");
    }
    sc.close();

  }
  
}
