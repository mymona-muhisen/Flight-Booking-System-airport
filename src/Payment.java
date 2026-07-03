import java.util.Date;

public class Payment {
    private Date paymentDate;
    private int amount;
    private Traveler traveler;
    private Ticket ticket;
    private Flight flight;


    public Payment(Ticket ticket,Date paymentDate,Flight flight  ,Traveler traveler) {
        this.paymentDate = paymentDate;
        this.flight=flight;
        this.amount =flight.getCategory().getPrice() ;
        this.traveler = traveler;
        this.ticket=ticket;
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

    public Date getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(Date paymentDate) {
        this.paymentDate = paymentDate;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public Traveler getTraveler() {
        return traveler;
    }

    public void setTraveler(Traveler traveler) {
        this.traveler = traveler;
    }

}
