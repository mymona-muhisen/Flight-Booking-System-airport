import org.w3c.dom.ls.LSOutput;

import javax.management.BadStringOperationException;
import javax.swing.text.TabExpander;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;
public class Services {
    private ArrayList<Booking>bookings=new ArrayList<>();
    private ArrayList<Flight>flights=new ArrayList<>();
    private /*static*/ ArrayList<Payment> payments = new ArrayList<>();
    private ArrayList<Traveler>travelers=new ArrayList<>();
    private /*static*/ ArrayList<Cancellation> cancellations = new ArrayList<>();
    private ArrayList<Account>accounts=new ArrayList<>();
    private ArrayList<Employee>employees=new ArrayList<>();
    private  PasswordManager passwordManager;
    private ArrayList<Ticket>tickets=new ArrayList<>();
    private Traveler lastAddedTraveler;
    private Account lastAdeddAccount;

    public void addTicket(Ticket ticket){
        tickets.add(ticket);
    }

    public Services( PasswordManager passwordManager) {
        flights = new ArrayList<>();
        bookings = new ArrayList<>();
        tickets = new ArrayList<>();
        this.accounts = new ArrayList<>();
        employees = new ArrayList<>();
        this.passwordManager = passwordManager;

    }

    public void setBookings(ArrayList<Booking> bookings) {
        this.bookings = bookings;
    }

    public void setFlights(ArrayList<Flight> flights) {
        this.flights = flights;
    }

    public ArrayList<Traveler> getTravelers() {
        return travelers;
    }

    public void setTravelers(ArrayList<Traveler> travelers) {
        this.travelers = travelers;
    }


    public  void addFlight(Flight flight){
        flights.add(flight);
    }
    public  void addBooking(Booking booking){
        bookings.add(booking);
    }
    public  void addTraveler(Traveler traveler){
        travelers.add(traveler);
        lastAddedTraveler = traveler;
    }
    public Traveler getLastAddedTraveler() {
        return lastAddedTraveler; // إرجاع المسافر الأخير المضاف
    }
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    public ArrayList<Flight> getFlights() {
        return flights;
    }
    public Flight getFlight(int index) {
        if(index>0) {
            for (Flight flight : flights) {
                if (index == flight.getIndex())
                    return flight;
            }
        }
        return null;
    }
     public void disply ( )
    {
        for(Flight flight : flights){
            System.out.println( flight.toString() );
        }
    }

        public void addAcount(Account account){
       accounts.add(account);
    }

    public boolean checkAccount (String email,String  password) {
        Account newAccount = new Account(email, password);
        boolean accountExists = false;
        for (Account existingAccount : accounts) {
            if (existingAccount.getEmail().equals(email) ) {
                newAccount=existingAccount;
                accountExists = true;

                for (Employee employee :employees) {
                    if(employee.getAccount().equals(existingAccount)){
                        System.out.println("This account is an employee account.");
                    }
                }
                for (Traveler traveler:travelers) {
                    if(traveler.getAccount().equals(existingAccount)){
                        System.out.println("This account is a traveler account.");
                        return true;
                    }
                }
                break;
            }
        }

        if (!accountExists) {
            accounts.add(newAccount);
             lastAdeddAccount = newAccount;
            System.out.println("Account added successfully.");
        }
        return false;

    }
    public Account getLastAdeddAccount() {

        return lastAdeddAccount;
    }





    public String getAccount(String email) {
        return accounts.toString();
    }

    public ArrayList<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(ArrayList<Account> accounts) {
        this.accounts = accounts;
    }

    public ArrayList<Ticket> getTickets() {
        return tickets;
    }

    public void setTickets(ArrayList<Ticket> tickets) {
        this.tickets = tickets;
    }

   public ArrayList<Flight> searchFlights(String destination,String flightDate , Integer availableSeats) {
       ArrayList<Flight> results = new ArrayList<>();
       for (Flight flight : flights) {
           boolean matches = true;

           if (destination != null && !destination.isEmpty() && !flight.getDestination().equalsIgnoreCase(destination)) {
               matches = false;
           }
           if (flightDate!= null  && !flightDate.isEmpty() && !flight.getFlightDate().equals(flightDate)) {
               matches = false;
           }

           if (availableSeats != null && availableSeats != 0) {
               if (flight.getRemainingSeats() < availableSeats) {
                   matches = false;
               }

           }
           if (matches) {
               results.add(flight);

           }

       }
       return results;
   }

    public List<Flight> searchAndSortFlights(String destination, String flightDate , Integer availableSeats, boolean ascending) {
        ArrayList<Flight> results = new ArrayList<>();
        for (Flight flight : flights) {
            boolean matches = true;

            if (destination != null && !destination.isEmpty() && !flight.getDestination().equalsIgnoreCase(destination)) {
                matches = false;
            }
            if (flightDate!= null  && !flightDate.isEmpty() && !flight.getFlightDate().equals(flightDate)) {
                matches = false;
            }
            if (availableSeats != null && availableSeats != 0) {
                if (flight.getRemainingSeats() < availableSeats) {
                    matches = false;
                }
            }

            if (matches) {
                results.add(flight);
            }
        }

        Comparator<Flight> comparator = Comparator.comparingDouble(flight -> flight.getCategory().getPrice());
        if (!ascending) {
            comparator = comparator.reversed();
        }
        results.sort(comparator);

        return results;
    }

    public boolean bookFlight(int selectedFlightNumber,Traveler traveler) {
        Flight selectedFlight = null;
        for (Flight flight : flights) {
            if (flight.getIndex() == selectedFlightNumber) {
                selectedFlight = flight;
                break;
            }
        }

        if (selectedFlight != null) {
            if (selectedFlight.getRemainingSeats() > 0) {
                    if (traveler.getBalance() >= selectedFlight.getPrice()) {
                        System.out.println("Flight booked heading to" + selectedFlight.getDestination() );

                        traveler.deductBalance(selectedFlight.getPrice());
                        System.out.println("The amount was deducted" + selectedFlight.getPrice() + " Out of your balance.");
                        System.out.println(" your balance after booking : " + traveler.getBalance() );
                        Ticket ticket= new Ticket(traveler,selectedFlight);
                        addTicket(ticket);
                        Payment payment= new Payment(ticket,new Date(),selectedFlight,traveler);
                        payments.add(payment);
                        Booking booking= new Booking(new Date(),selectedFlight,ticket,payment,traveler);
                        bookings.add(booking);
                        selectedFlight.reduceAvailableSeats();
                        System.out.println("A seat has been reserved. Seats available now : " + selectedFlight.getRemainingSeats());
                        System.out.println(" Your Ticket Number : " + ticket.getTickeNum());
                        issueTicket(booking);
                        return true;

                    } else {
                        System.out.println("The booking is pending. Your balance is not enough to book this flight.");
                    }

            } else {
                System.out.println("Sorry, there are no more seats available on this flight.");
            }
        } else {
            System.out.println("Sorry, the flight number you have chosen is incorrect. Please try again.");
        }
        return false;
    }

    public void issueTicket(Booking booking) {
        try {
            FileWriter fileWriter = new FileWriter("ticket.txt");
            fileWriter.write("Ticket Information\n");
            fileWriter.write("--------------------\n");
            fileWriter.write("Ticket Number : " + booking.getTicket().getTickeNum() + "\n");
            fileWriter.write("Passenger Name: " + booking.getTicket().getTraveler().getName() + "\n");
            fileWriter.write("Flight Number : " + booking.getFlight().getIndex() + "\n");
            fileWriter.write("Number of Passengers: " + booking.getTicket().getNumberOfPassengers() + "\n");
            fileWriter.write("Booking Date: " + booking.getFlight().getFlightDate() + "\n");
            fileWriter.write("Flight Destination : " + booking.getFlight().getDestination() + "\n");
           // fileWriter.write("Price : " + booking.getFlight().getPrice() + "\n");
            fileWriter.write("Departure Time: " + booking.getFlight().getArrivalTime() + "\n");
            fileWriter.write("Arrival Time: " + booking.getFlight().getArrivalTime() + "\n");
            fileWriter.write("Flight Duration: " + booking.getFlight().getFlightTime() + "\n");
            fileWriter.write("Class: " + booking.getFlight().getCategory() + "\n");
            fileWriter.write("Total Amount: $" + booking.getPayment().getAmount() + "\n");
            fileWriter.close();

            System.out.println("Ticket issued successfully. Check 'ticket.txt' file.");
        } catch (IOException e) {
            System.out.println("Error issuing ticket: " + e.getMessage());
        }
    }

    public ArrayList<Payment> getPayments(int travelerId) {
        ArrayList<Payment> userPayments = new ArrayList<>();
        for (Payment payment : payments) {
            if (payment.getTraveler().getTravelerId()==(travelerId)) {
                userPayments.add(payment);
            }
        }
        return userPayments;
    }

    public ArrayList<Booking> getBookings(int travelerId) {
        ArrayList<Booking> userBooking = new ArrayList<>();
        for (Booking booking : bookings) {
            if (booking.getTraveler().getTravelerId()==(travelerId)) {
                userBooking.add(booking);
            }
        }
        return userBooking;
    }

    public void setPayments(ArrayList<Payment> payments) {
        this.payments = payments;
    }


    public ArrayList<Cancellation> getCancellations(int travelerId) {
        ArrayList<Cancellation> userCancellation = new ArrayList<>();
        for (Cancellation cancellation : cancellations) {
            if (cancellation.getPayment().getTraveler().getTravelerId()==(travelerId)) {
                userCancellation.add(cancellation);
            }
        }
        return userCancellation;
    }

    public void setCancellations(ArrayList<Cancellation> cancellations) {
        this.cancellations = cancellations;
    }

    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(ArrayList<Employee> employees) {
        this.employees = employees;
    }

    public PasswordManager getPasswordManager() {
        return passwordManager;
    }

    public void setPasswordManager(PasswordManager passwordManager) {
        this.passwordManager = passwordManager;
    }

    public void cancellation (int ticketNumber){

        Payment paymentToCancel = null;
        for (Payment payment : payments) {
            if (payment.getTicket().getTickeNum() == ticketNumber) {
                paymentToCancel = payment;
                break;
            }
        }

        if (paymentToCancel != null) {
            Flight flight = paymentToCancel.getTicket().getFlight();
            Ticket ticket = paymentToCancel.getTicket();

            flight.cancelSeat();
            double refundAmount = paymentToCancel.getAmount() * (2.0 / 3.0);
            paymentToCancel.getTraveler().refund(refundAmount);
            System.out.println("Your balance after cancellation : "+paymentToCancel.getTraveler().getBalance());
            LocalDate cancellationDate = LocalDate.now();
            Cancellation cancellation = new Cancellation(cancellationDate, refundAmount, paymentToCancel);
            cancellations.add(cancellation);
            System.out.println("Ticket canceled successfully. Refund amount: " + refundAmount);

        } else {
            System.out.println("Invalid ticket number.");
        }
    }

    public void displayAllPayments() {
        System.out.println("All Payments:");
        for (Payment payment : payments) {
            System.out.println("Payment Date: " + payment.getPaymentDate() + ", Amount: " + payment.getAmount() +
                    ", Flight Number: " + payment.getTicket().getFlight().getIndex());
        }
    }

    public void displayAllCancellations() {
        System.out.println("All Cancellations:");
        for (Cancellation cancellation : cancellations) {
            System.out.println("Cancellation Date: " + cancellation.getCancellationDate() + ", Refund Amount: "
                    + cancellation.getRefundAmount() + ", Flight Number: "
                    + cancellation.getPayment().getTicket().getFlight().getIndex());
        }
    }
    public void dataBase(){
       saveFlightData();
    }

    private void saveFlightData() {
            String filename = "allFlights.txt";
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
                for (Flight flight : flights) {
                    writer.write(flight.toString());
                    writer.newLine();
                }
            } catch (IOException e) {
                System.err.println("Error saving all flight data: " + e.getMessage());
            }


    }


    private void updateFlightData() {
        String filename = "allFlights.txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            for (Flight flight : flights) {
                writer.write(flight.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error updating flight data: " + e.getMessage());
        }
    }
    }




