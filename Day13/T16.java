package Day13;

public class T16 {
  public static void main(String[] args) {
    int count=0;
    int nums=8723;
    while (nums>0) {
      count++;
      nums=nums/10;
      
    }
    System.out.println(count);
  }
  
}
