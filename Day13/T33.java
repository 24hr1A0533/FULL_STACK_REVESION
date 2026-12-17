package Day13;

public class T33 {
  public static void main(String[] args) {
    int num=9328;
    int sum=0;
    int digit=0;
    while (num>0) {
      digit=num%10;
      sum +=digit;
      num /=10;
          
    }
    System.out.println(sum);
  }
  
}
