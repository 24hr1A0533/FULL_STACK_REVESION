package Day8.task1;
import java.sql.*;
import java.util.Scanner;

public class Q29 {
  public static void main(String[] args) {
     try{
      Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/company_db","root","password@123");
      Scanner sc=new Scanner(System.in);
      System.out.println("eneter id: ");
      int id =sc.nextInt();
      sc.nextLine();
      System.out.println("ENter the name:");
      String name=sc.nextLine();
      System.out.println("enter the designation");
      String age =sc.nextLine();
      System.out.println("enter the department :");
      String dep=sc.nextLine();
      System.out.println("Enter the salary:");
      double salary=sc.nextDouble();

      


      PreparedStatement ps=con.prepareStatement("insert into employees values(?,?,?,?,?)");
      ps.setInt(1, id);
      ps.setString(2,name);
      ps.setString(3, age);
      ps.setString(4, dep);
      ps.setDouble(5, salary);
      ps.executeUpdate();

      ps.close();



      PreparedStatement ps1=con.prepareStatement("select * from employees");
      ResultSet rs=ps1.executeQuery();
      while (rs.next()) {

      System.out.println(
      rs.getInt("employee_id")+
      rs.getString("employee_name")+
      rs.getString("designation")+
      rs.getString("department")+
      rs.getDouble("salary")
      );
        
      }
      rs.close();
      ps1.close();


      System.out.println(" enetr id to update employee :");
      int ids=sc.nextInt();
      System.out.println("Enter the new salary:");
      
      double markss=sc.nextDouble();


      PreparedStatement ps2=con.prepareStatement("update employees set salary=? where employee_id=?");
      ps2.setDouble(1, markss);
      ps2.setInt(2, ids);
      ps2.executeUpdate();
      ps2.close();

      System.out.println("Enter a id to delete a employee  ");
      int deid=sc.nextInt();
      PreparedStatement ps3=con.prepareStatement("delete from employees where employee_id=?");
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
