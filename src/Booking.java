import java.util.Date;

public class Booking {

    private int seatNum;
    private Date bookingDate;
    private String status;
    private Flight flight;
    private Ticket ticket;
    private Payment payment;
    private Traveler traveler;

    public Booking(  Date bookingDate, Flight flight,Ticket ticket,Payment payment,Traveler traveler) {
        this.payment=payment;
        this.traveler=traveler;
        this.bookingDate = bookingDate;
        this.flight = flight;
        this.ticket=ticket;
    }
    public int getSeatNum() {
        return seatNum;
    }

    public void setSeatNum(int seatNum) {
        this.seatNum = seatNum;
    }

    public Traveler getTraveler() {
        return traveler;
    }

    public void setTraveler(Traveler traveler) {
        this.traveler = traveler;
    }

    public Date getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(Date bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }
}
