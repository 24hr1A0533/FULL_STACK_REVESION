package Day12;
class Employee{
  int employeId;
  String employeName;
  double salary;
  String department;
  public Employee(int employeId, String employeName, double salary, String department) {
    this.employeId = employeId;
    this.employeName = employeName;
    this.salary = salary;
    this.department = department;
  }
  void display(){
    double HRA=salary*20/100;
    double DA=salary*10/100;
    double grossSalary=salary+HRA+DA;
    double deduction=grossSalary*5/100;
    System.out.println("name:"+employeName);
    System.out.println("Employe id:"+employeId);
    System.out.println("salary:"+salary);
    System.out.println("HRA:"+HRA);
    System.out.println("Duction:"+deduction);
    System.out.println("NetSalary:"+(grossSalary-deduction));





  }
  
}
public class D12T4 {
  public static void main(String[] args) {
    Employee obj1=new Employee(101, "kishu", 12000, "cse");
    Employee obj2=new Employee(102, "anu", 2982, "cse");
    Employee obj3=new Employee(103, "qwj", 8273327, "ces");
    obj1.display();
    System.out.println();
    obj2.display();
    System.out.println();
    obj3.display();
  }
  
}
