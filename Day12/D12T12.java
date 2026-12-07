package Day12;
class Employeee{
  int employeeId=101;
  String name="kishu";
  String department="science";

  void display(){
    System.out.println("details");
  }
}
  class TeachingStaff extends  Employeee{

    String subject="hindi";
    String teachingHours="20";

    void display(){
       System.out.println("emplyee id:"+employeeId);
      System.out.println("employee name:"+name);
      System.out.println("Department:"+department);
      System.out.println("Subject:"+subject);
      System.out.println("Teaching hours:"+teachingHours);
    }

  }
  class NonTeachingStaff extends Employeee{
    String job="clerk";
    String role="taking attendance";
    double workingHours=99d;


    void display(){
      System.out.println("emplyee id:"+employeeId);
      System.out.println("employee name:"+name);
      System.out.println("Department:"+department);
      System.out.println("job:"+job);
      System.out.println("role:"+role);
      System.out.println("working hours:"+workingHours);
    }



  }
public class D12T12 {
  public static void main(String[] args) {
    Employeee obj = new TeachingStaff();
    Employeee obj1= new NonTeachingStaff();
    obj.display();
    System.out.println();
    obj1.display();
    
    
  }
}
  

