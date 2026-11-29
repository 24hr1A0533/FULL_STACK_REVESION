package Day7;
import java.util.Scanner;
import java.sql.*;


class Student{

  private int student_id;
  private String student_name;
  private int age;
  private String department;
  private String email;


  Student(int student_id,String student_name,int age,String department,String email){
    this.student_id=student_id;
    this.student_name=student_name;
    this.age=age;
    this.department=department;
    this.email=email;
  }

  public int getStudent_id() {
    return student_id;
  }

  public void setStudent_id(int student_id) {
    this.student_id = student_id;
  }

  public String getStudent_name() {
    return student_name;
  }

  public void setStudent_name(String student_name) {
    this.student_name = student_name;
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    this.age = age;
  }

  public String getDepartment() {
    return department;
  }

  public void setDepartment(String department) {
    this.department = department;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }
}

  class StudentDAO{

    void dataBase(Student ref){
    try{

    Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/day7","root","password@123");

    PreparedStatement ps=con.prepareStatement("insert into students values(?,?,?,?,?)");

    ps.setInt(1, ref.getStudent_id());
    ps.setString(2, ref.getStudent_name());
    ps.setInt(3, ref.getAge());
    ps.setString(4,ref.getDepartment());
    ps.setString(5,ref.getEmail());

    ps.executeUpdate();
    ps.close();

    PreparedStatement ps1=con.prepareStatement("select * from students");
    ResultSet rs=ps1.executeQuery();
    while(rs.next()){
      System.out.println(
        rs.getInt("student_id")+
        rs.getString("student_name")+
        rs.getInt("age")+
        rs.getString("department")+
        rs.getString("email")
      );
    }
    rs.close();
    ps1.close();






    





    }catch(Exception e){

      System.out.println(e + "something went wrong");
    }

  }
}



public class D7T1 {
  public static void main(String[] args) {

    Student obj = new Student(102, "kishore", 20, "cse", "cskishore@gmail.com");
    StudentDAO obj1= new StudentDAO();
    obj1.dataBase(obj);
    
  }
  
}
