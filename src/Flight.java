import java.time.LocalDate;
import java.util.*;

public class Flight {
    private int index;
    private static int count = 1;
    private String destination;
    private LocalDate flightDate;
    private String arrivalTime;
    private String flightTime;
    private int numOfSeats;
    private int remainingSeats;
    private double price;
    private String airLine;
    private FlightCategory category;



    public Flight() {
        System.out.println("default");
    }

    public Flight(String destination, String date , String arrivalTime, String flightTime, int numOfSeats, int remainingSeats,String airLine/*, ArrayList<Booking> bookings*/,FlightCategory category) {
        this.price=category.getPrice();
        this.index=count;
        this.destination = destination;
        this.flightDate=LocalDate.parse(date);
        this.arrivalTime = arrivalTime;
        this.flightTime = flightTime;
        this.numOfSeats = numOfSeats;
        this.remainingSeats = remainingSeats;
        this.airLine = airLine;
//      this.airLine=airLine;
//        this.bookings = bookings;
        this.category = category;
        count++;
    }
    public FlightCategory getCategory() {
        return category;
    }

    public void setCategory(FlightCategory category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public LocalDate getFlightDate() {
        return flightDate;
    }

    public void setFlightDate(LocalDate flightDate) {
        this.flightDate = flightDate;
    }

    public void reduceAvailableSeats() {
        if (remainingSeats > 0) {
            remainingSeats--;
        } else {
            System.out.println("No available seats.");
        }
    }
    public void cancelSeat(){
        remainingSeats++;
    }


    public String getAirLine() {
        return airLine;
    }

    public void setAirLine(String airLine) {
        this.airLine = airLine;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }



    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public String getFlightTime() {
        return flightTime;
    }

    public void setFlightTime(String flightTime) {
        this.flightTime = flightTime;
    }

    public int getNumOfSeats() {
        return numOfSeats;
    }

    public void setNumOfSeats(int numOfSeats) {
        this.numOfSeats = numOfSeats;
    }

    public int getRemainingSeats() {
        return remainingSeats;
    }

    public void setRemainingSeats(int remainingSeats) {
        this.remainingSeats = remainingSeats;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    @Override
    public String toString() {
        return "Flight{" + "flight number = "+ index + '\'' +
                 " ,category =" + category + '\''+
                 " ,price =" + category.getPrice() +'\''+
                " , destination='" + destination + '\'' +
                ", date =" + flightDate +
                ", arrivalTime='" + arrivalTime + '\'' +
                ", flightTime='" + flightTime + '\'' +
                ", numOfSeats=" + numOfSeats +
                ", remainingSeats=" + remainingSeats +
                ", airLine='" + airLine + '\'' +
                "}\n";
    }
}
