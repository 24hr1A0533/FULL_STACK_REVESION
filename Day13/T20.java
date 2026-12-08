package Day13;

public class T20 {
  public static void main(String[] args) {
  int num=9812;
  int digit=0;
  int reverse=0;
  while(num>0){
    digit=num%10;
    reverse=digit+reverse*10;
    num =num/10;
  }  
  System.out.println(reverse);
  }
  
}
