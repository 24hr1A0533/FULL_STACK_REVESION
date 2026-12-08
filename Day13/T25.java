package Day13;

public class T25 {
  public static void main(String[] args) {
    int[] arr={1,2,3,4,5,6,-7};
    boolean flag=false;
    for(int k:arr){
      if(k<0){
        System.out.println("negative number is there in array");
        flag=true;
        break;
      }
    }
    if(!flag){
      System.out.println("no negative numbers");
    }
  }
  
}
