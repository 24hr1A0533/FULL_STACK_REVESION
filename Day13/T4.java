package Day13;

public class T4 {
  public static void main(String[] args) {
     int[] arr={1,2,3,4,5,6,7,8};
     int even=0;
     int odd=0;
     for(int k:arr){
      if(k%2==0){
        even++;
      }else{
        odd++;
      }
     }
     System.out.println("Even:"+even+"   odd:"+odd);
  }
  
}
