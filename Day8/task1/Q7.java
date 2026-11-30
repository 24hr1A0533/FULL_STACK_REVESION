package Day8.task1;

class Student {
  private int student_id;
  private String studentName;
  private int marks;
  public Student(int student_id, String studentName , int marks ) {
    this.student_id = student_id;
    this.studentName = studentName;
    this.marks=marks;

  }
  public int getStudent_id() {
    return student_id;
  }
  public void setStudent_id(int student_id) {
    this.student_id = student_id;
  }
  public String getStudentName() {
    return studentName;
  }
  public void setStudentName(String studentName) {
    this.studentName = studentName;
  }
  public void display(){
    System.out.println(student_id+" :"+studentName+" : "+marks);
  }

}
public class Q7 {
  public static void main(String[] args) {
    Student s=new Student(101, "kishu", 90);
    s.display();
    
  }
  
}
