package Day12;
class Patient{
  private int patientId;
  private String name;
  private int age;
  private String disease;
  private String fee;
  public int getPatientId() {
    return patientId;
  }
  public void setPatientId(int patientId) {
    this.patientId = patientId;
  }
  public String getName() {
    return name;
  }
  public void setName(String name) {
    this.name = name;
  }
  public int getAge() {
    return age;
  }
  public void setAge(int age) {
    this.age = age;
  }
  public String getDisease() {
    return disease;
  }
  public void setDisease(String disease) {
    this.disease = disease;
  }
  public String getFee() {
    return fee;
  }
  public void setFee(String fee) {
    this.fee = fee;
  }

  void display(){

    if(age>=18&&fee.equals("paid")){
        System.out.println("patientb name :"+name);
    System.out.println("patient id:"+patientId);
    System.out.println("Patient age:"+age);
    System.out.println("Patient disease:"+disease);
    System.out.println("Consultation fee:"+ fee);
    }else{
      System.out.println("something went wrong");
    }
  
  }
  
}
public class D12T8 {
public static void main(String[] args) {
    Patient obj = new Patient();
  obj.setName("kishu");
  obj.setAge(19)  ;
  obj.setDisease("corena");
  obj.setFee("paid");
  obj.setPatientId(101);

  obj.display();
}
  
}
