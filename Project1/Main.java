package Project1;
import Project1.Database.*;

public class Main {
  public static void main(String[] args) {
    try {
      Db.connection();
    } catch (Exception e) {
      System.out.println("Database connection failed: " + e.getMessage());
    }
  }
}
