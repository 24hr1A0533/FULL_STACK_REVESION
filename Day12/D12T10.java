package Day12;
class EmployeeAccount{
  int employeeID=238748;
  String username="kishu";
  private int password=1234;
  String accesslevel="any where in india";


  void changePassword(int newpass,int oldpass){
      if(password==oldpass){
        password=newpass;
      }else{
        System.out.println("your old password is wrong");
      }
  }
  void displayEmployeeDetails(){
    System.out.println("EMPLOYEE id:"+employeeID );
    System.out.println("Employee Name:"+username);
    System.out.println("access level:"+accesslevel);
  }

}
public class D12T10 {
  public static void main(String[] args) {
    EmployeeAccount obj = new EmployeeAccount();
    obj.changePassword(2209, 1234);
    obj.displayEmployeeDetails();
  }
  
}
