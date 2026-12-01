package Day7;

import java.sql.*;

public class Demoo {
  public static void main(String[] args) {

    try{
      try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/navya","root","password@123")) {
        con.isValid(1);
      }
      System.out.println("connection done");
      //insert 

      // PreparedStatement ps=con.prepareStatement("insert into student values (?,?)");
      // ps.setInt(1, 102);
      // ps.setString(2, "kishu");
       
      // System.exit(0);
      // ps.executeUpdate();
      // System.out.println("v up");
      // PreparedStatement ps=con.prepareStatement("select * from student");
      // ResultSet rs=ps.executeQuery();

      // while (rs.next()) {
      //  int id=rs.getInt("id");
      //  String name=rs.getString("name");

      //  System.out.println(id);
      //  System.out.println(name);

        
      // }
    //   PreparedStatement ps=con.prepareStatement("update student set name=?  where id=? ");
    //   ps.setString(1, "iceee");
    //   ps.setInt(2, 102);

    //  int rows= ps.executeUpdate();
    //  System.out.println(rows);


    //     PreparedStatement ps=con.prepareStatement("delete from student where id=102");
    //  int rows= ps.executeUpdate();
    //  System.out.println(rows);
      // ArrayList <String> food=new ArrayList<>();
      // food.add("samosa");
      // food.add("biryani");
      // food.add("chelli");
      // food.add("edly");


      // Iterator<String> it=food.iterator();
      // while (it.hasNext()) {
      //   System.out.println(it.next());
        
      // }






    }catch (Exception e){
      System.out.println(e);
    }
    
  }
  
}
