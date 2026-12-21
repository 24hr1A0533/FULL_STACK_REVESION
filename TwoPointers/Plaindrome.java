package TwoPointers;

public class Plaindrome {
  public static void main(String[] args) {
    String name="madam";
     int size=name.length();
    int low=0;
    int high=size-1;
    boolean flag=true;
    while(low<high){
      if(name.charAt(low)==name.charAt(high)){
      
        low++;
        high--;
      }
      else{
         flag=false;
        System.out.println("not a palindrome");
        break;
      }
    }if(flag){
      System.out.println("palindrome");
    }

  }
  
}
