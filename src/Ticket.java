public class Ticket {
    private int tickeNum;
    private static int count=1;
    private Flight flight;
    private int numberOfPassengers;
    private Traveler traveler;


    public Ticket(Traveler traveler,Flight flight) {
        this.tickeNum=count;
        this.traveler=traveler;
        this.flight=flight;
        this.numberOfPassengers = flight.getNumOfSeats()-flight.getRemainingSeats();
        count++;
    }

    public Traveler getTraveler() {
        return traveler;
    }

    public void setTraveler(Traveler traveler) {
        this.traveler = traveler;
    }

    public int getNumberOfPassengers() {
        return numberOfPassengers;
    }

    public void setNumberOfPassengers(int numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
    }

    public Flight getFlight() {
        return flight;
    }

    public int getTickeNum() {
        return tickeNum;
    }

    public void setTickeNum(int tickeNum) {
        this.tickeNum = tickeNum;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }
}
