package Day13;

public class T24 {
  public static void main(String[] args) {
      int[] arr={1,2,3,4,5,6,7};
    int smallest=Integer.MAX_VALUE;;
     for(int k:arr){
      if(k<smallest){
        smallest=k;
      }
     }
     System.out.println(smallest);
  }
  
}
