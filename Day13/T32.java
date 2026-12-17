package Day13;

public class T32 {
  public static void main(String[] args) {
    int num=2000;
    int count=0;
    while(num>0){
      num=num/5;
      count++;
    }
    System.out.println(count);
  }
  
}
