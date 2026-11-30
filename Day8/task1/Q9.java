package Day8.task1;
import java.sql.*;
import java.util.*;


public class Q9 {
  public static void main(String[] args) {
    try{
      Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/college_db","root","password@123");
      Scanner sc=new Scanner(System.in);
      System.out.println("eneter id: ");
      int id =sc.nextInt();
      sc.nextLine();
      System.out.println("ENter the name:");
      String name=sc.nextLine();
      System.out.println("enter the age ");
      int age =sc.nextInt();
      System.out.println("enter the department :");
      sc.nextLine();
      String dep=sc.nextLine();
      System.out.println("Enter the marks:");
      double marks=sc.nextDouble();

      


      PreparedStatement ps=con.prepareStatement("insert into students values(?,?,?,?,?)");
      ps.setInt(1, id);
      ps.setString(2,name);
      ps.setInt(3, age);
      ps.setString(4, dep);
      ps.setDouble(5, marks);
      ps.executeUpdate();

      ps.close();



      PreparedStatement ps1=con.prepareStatement("select * from students");
      ResultSet rs=ps1.executeQuery();
      while (rs.next()) {

      System.out.println(
      rs.getInt("student_id")+
      rs.getString("student_name")+
      rs.getInt("age")+
      rs.getString("department")
      );
        
      }
      rs.close();
      ps1.close();


      System.out.println(" enetr id to update student :");
      int ids=sc.nextInt();
      System.out.println("Enter the new marks:");
      sc.nextLine();
      double markss=sc.nextDouble();


      PreparedStatement ps2=con.prepareStatement("update students set marks=? where student_id=?");
      ps2.setDouble(1, markss);
      ps2.setInt(2, ids);
      ps2.executeUpdate();
      ps2.close();

      System.out.println("Enter a id to delete a student  ");
      int deid=sc.nextInt();
      PreparedStatement ps3=con.prepareStatement("delete from students where student_id=?");
      ps3.setInt(1, deid);
      ps3.executeUpdate();
      ps3.close();
      con.close();
      sc.close();


    }catch(Exception e){
      System.out.println( e);
    }
  }
}
