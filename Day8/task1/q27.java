package Day8.task1;

class Employee{
  private int  employeeId;
  private String employeeName;
  private double salary;
  public Employee(int employeeId, String employeeName, double salary) {
    this.employeeId = employeeId;
    this.employeeName = employeeName;
    this.salary = salary;
  }
  public int getEmployeeId() {
    return employeeId;
  }
  public void setEmployeeId(int employeeId) {
    this.employeeId = employeeId;
  }
  public String getEmployeeName() {
    return employeeName;
  }
  public void setEmployeeName(String employeeName) {
    this.employeeName = employeeName;
  }
  public double getSalary() {
    return salary;
  }
  public void setSalary(double salary) {
    this.salary = salary;
  }

  void display(){
    System.out.println(employeeId+" : "+employeeName+" : "+salary);
  }
  
}

public class q27 {
  public static void main(String[] args) {
  Employee obj = new Employee(101, "ammu", 9819);
  obj.display();
    
  }
  
}
