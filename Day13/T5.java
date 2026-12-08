package Day13;

public class T5 {
  public static void main(String[] args) {
    int target=11;
    boolean found=true;
     int[] arr={1,2,3,4,5,6,7,8,11};
     for(int k:arr){
      if(k==target){
        found=true;
      }
     }
     if(found==false){
      System.out.println("not found");
     }else{
      System.out.println("found");
     }
  }
  
}
