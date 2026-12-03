package Day11;

public class Q21 {
  public static void main(String[] args) {
    int count=0;
    int[] num={2,3,2,5,3,2,5,7};
    boolean[] flag=new boolean[num.length];
    
    for(int i=0;i<num.length;i++){
      if(flag[i]){
        continue;
      }
        count=0;
        for(int j=0;j<num.length;j++){
          if(num[i]==num[j]){
            count++;
            flag[j]=true;
          }
        }
        System.out.println("number of "+num[i]+" is "+count);
    }
    
  }
  
}
