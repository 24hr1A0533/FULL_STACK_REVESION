package Day11;

public class Q12 {
  public static void main(String[] args) {
    int[] arr={1,2,3,0,0,-1,-2,-3};
    int positiveCount=0;
    int negativeCount=0;
    int zeroCount=0;
    for(int k:arr){
      if(k>0){
        positiveCount++;
      }else if(k<0){
        negativeCount++;
      }else{
        zeroCount++;
      }
     
  }
   System.out.println("Postive count :"+positiveCount);
      System.out.println("negative count"+negativeCount);
      System.out.println("zero count :"+zeroCount);
    }
  
}
