package Day11;

public class Q20 {
  public static void main(String[] args) {
    int []arr={12,35,1,10,34,35};

    int largest=Integer.MIN_VALUE;
    int secondLargest=Integer.MIN_VALUE;
    for(int k:arr){
      if(k>largest){
        secondLargest=largest;
        largest=k;
      }else if(k!=largest && k>secondLargest){
        secondLargest=k;
      }

    }


    
    System.out.println("second larger:"+secondLargest);

  }
  
}
