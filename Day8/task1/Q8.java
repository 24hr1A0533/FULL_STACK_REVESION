package Day8.task1;
class Student00{
  int studentid=533;
  String student_name="kishu";
  void display(){
    System.out.println(studentid+" "+student_name);
  }
}
class ScholarshipAmount extends  Student00{
  int scholarshipamount= 90000000;

  void display(){
    System.out.println("student id:"+studentid);
    System.out.println("studnet name:"+ student_name);
    System.out.println("Schollarship amount:"+scholarshipamount);
  }

}
public class Q8 {
  public static void main(String[] args) {
     ScholarshipAmount obj = new ScholarshipAmount();
     obj.display();
  }
 
  
  
}
