package Day13;

public class T19 {
  public static void main(String[] args) {
    int num=98747;
    int max=0;
    int digit=0;
    while(num>0){
      digit=num%10;
      if(digit>max){
        max=digit;
      }
      num=num/10;
    }
    System.out.println(max);
  }
  
}
