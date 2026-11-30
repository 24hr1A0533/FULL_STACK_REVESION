package Day8.task1;

class Employee99{
  int employeeid=102;
  String emplyeeName="abhi";
  double basicsalary=2999;
  double displaySalary(){
    return  basicsalary;
  }

}
class Developer extends Employee99 {

    @Override
    double displaySalary() {
        return basicsalary + (basicsalary * 10 / 100.0);
    }
}
public class Q28 {
public static void main(String[] args) {
   Developer obj=new Developer();
   System.out.println(obj.displaySalary());
}
 
  
  
}
