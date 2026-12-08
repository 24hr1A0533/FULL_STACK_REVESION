package Day13;

public class T22 {
  public static void main(String[] args) {
     int[] arr={1,2,3,4,5,6,7};
     int avg=0;
     int sum=0;
     for(int k:arr){
        sum+=k;
     }
     avg=sum/arr.length;
     System.out.println("avaerage:"+avg);
  }
  
}
