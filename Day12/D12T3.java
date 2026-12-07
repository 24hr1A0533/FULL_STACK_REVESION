package Day12;
class Student{
  int studentId;
  String name;
  String department;
  double physics;
  double biology;
  double maths;

  public Student(int studentId, String name, String department, double physics, double biology, double maths) {
    this.studentId = studentId;
    this.name = name;
    this.department = department;
    this.physics = physics;
    this.biology = biology;
    this.maths = maths;
  
  
  }



 


  void studentdatails(){
    System.out.println(studentId);
    System.out.println(name);
    System.out.println(department);
    System.out.println("biology:"+biology);
    System.out.println("physics:"+physics);
    System.out.println("Maths:"+maths);
      double totalMarks=physics+biology+maths;
  double percentage=(totalMarks/300)*100;
    System.out.println("Total Marks:"+totalMarks);
    System.out.println("percentage:"+percentage);
     if(physics>35&&biology>35&&maths>35){
    System.out.println("Pass");
  }else{
    System.out.println("Fail");
  }
  }
  

}
public class D12T3 {
  public static void main(String[] args) {
    Student obj=new Student(101, "kishu", "cse", 99, 98, 98);
     Student obj1=new Student(101, "kishu", "cse", 99, 98, 98);
     Student obj2=new Student(101, "kishu", "cse", 99, 98, 98);
     Student obj3=new Student(101, "kishu", "cse", 99, 98, 98);
    obj2.studentdatails();
  }
  
}
