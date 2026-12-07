package Day12;
class Movie{
  String name;
  double price;
  int availableseats;
  int bookedSeats;
  
  public Movie(String name, double price, int availableseats, int bookedSeats) {
    this.name = name;
    this.price = price;
    this.availableseats = availableseats;
    this.bookedSeats = bookedSeats;
  }
  void bookTickets(int tickets){
    if(bookedSeats<=availableseats){
      availableseats -=tickets;
      bookedSeats +=tickets;
    }
    System.out.println("Total Ticket Cost :"+(tickets*price));
    

    

  }
  void cancelTickets(){


  }
  void availableSeats(){

  }
}
public class D12T6 {
  public static void main(String[] args) {
    
  }
  
}
