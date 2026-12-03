package Day11;

public class Q29 {
  public static void main(String[] args) {
    String name ="madam";
    int start=0;
    int end=name.length()-1;
    boolean ispalindrome=true;

    while(start<end){
      if(name.charAt(start) != name.charAt(end)){
        ispalindrome=false;
      }
      start++;
      end--;
    }
    if(ispalindrome){
      System.out.println("it is a palindrome");
    }else{
      System.out.println("it is not a palindrome");
    }


  }
  
}
