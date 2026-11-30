package Day8.task1;

class Employee{
  int employeeid=102;
  String emplyeeName="abhi";
  double basicsalary=2999;
  double displaySalary(){
    return  basicsalary;
  }

}
class Developer extends Employee{
  @Override 
  double displaySalary(){
    return basicsalary+(double)((10/100)*100);
  }
}
public class Q28 {
  
}
