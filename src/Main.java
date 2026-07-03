import javax.swing.*;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Date date= new Date();
        LocalDate cancellationDate = LocalDate.now();
        PasswordManager passwordManager = new PasswordManager();
        Services s = new Services(passwordManager);
        Flight flight= new Flight("Syria", "2024-10-15","4:00","10:00",200,50,"saudi",/*s.getBookings(),*/FlightCategory.FIRST_CLASS);
        Flight flight2= new Flight("Libya","2024-12-03","10 :00","5:00",200,90,"italy",/*s.getBookings(),*/FlightCategory.ECONOMY);
        Flight flight3= new Flight("saudi Arabia","2024-11-22","10 :00","5:00",200,34,"saudi",/*s.getBookings(),*/FlightCategory.BUSINESS_CLASS);
        Flight flight4= new Flight("Jordan","2024-10-16","10 :00","5:00",200,13,"saudi",/*s.getBookings(),*/FlightCategory.BUSINESS_CLASS);
        Flight flight5= new Flight("Syria", "2024-11-20","6:00","10:00",200,46,"saudi",/*s.getBookings(),*/FlightCategory.BUSINESS_CLASS);
        Flight flight6= new Flight("Libya","2024-12-03","10 :00","5:00",200,53,"italy",/*s.getBookings(),*/FlightCategory.FIRST_CLASS);
        Flight flight7= new Flight("saudi Arabia","2024-11-22","10 :00","5:00",200,32,"saudi",/*s.getBookings(),*/FlightCategory.ECONOMY);
        Flight flight8= new Flight("Jordan","2024-10-16","10 :00","5:00",200,38,"saudi",/*s.getBookings(),*/FlightCategory.FIRST_CLASS);


        s.addFlight(flight);
        s.addFlight(flight2);
        s.addFlight(flight3);
        s.addFlight(flight4);
        s.addFlight(flight5);
        s.addFlight(flight6);
        s.addFlight(flight7);
        s.addFlight(flight8);
        s.dataBase();
        try {
            while (true) {
                System.out.println("\nChoose an option:");
                System.out.println("1. View all flights");
                System.out.println("2. Search for a flight and filter the results");
                System.out.println("3. Search only");
                System.out.println("4. Add an account and verify the existence of an account or create a new acccount");
                System.out.println("5. Book a flight and Issuing a ticket in the form of a text file '\' Note : You must be a customer");
                System.out.println("6. Display all payments");
                System.out.println("7. Cancel a flight");
                System.out.println("8. Display all cancellations");
                System.out.println("9. Display all bookings");
                System.out.println("10. Exit");

                int choice = input.nextInt();
                input.nextLine();

                switch (choice) {
                    case 1:
                        // print flight`s info
                        System.out.println("print objects information : ");


                        s.disply();
                        break;
                    case 2:
                        //search then filter the results
                        try {

                                System.out.println("if you want to search for flights and sort the resuls enter the values you want\n you can leave blank the values you dont wantto search by");


                                System.out.println("enter the destination you want or click enter");
                                String DestinationValue = input.nextLine();
                                System.out.println("enter the number of available seats you want or enter 0");
                                Integer AvailableSeatsValue = input.nextInt();
                                input.nextLine();
                                System.out.println("enter the flight date (YYYY-MM-DD) or click enter");
                                String selectedDate = input.nextLine();
                                System.out.println("To display flights in ascending order, enter asc , to display products in descending order, enter anything else \n");
                                String order = input.nextLine();
                                boolean rankingAscending = order.equalsIgnoreCase("asc");
                                System.out.println("search results : \n");
                                System.out.println(s.searchAndSortFlights(DestinationValue, selectedDate, AvailableSeatsValue, rankingAscending));

                        } catch (InputMismatchException e) {
                            System.out.println("input error");
                        }
                        break;
                    case 3:
                        // search only
                        System.out.println("enter the destination you want or click enter");
                        String DestinationValue = input.nextLine();
                        System.out.println("enter the number of available seats you want or enter 0");
                        Integer AvailableSeatsValue = input.nextInt();
                        input.nextLine();
                        System.out.println("enter the flight date (YYYY-MM-DD) or click enter");
                        String selectedDate = input.nextLine();
                        System.out.println(s.searchFlights(DestinationValue, selectedDate, AvailableSeatsValue));
                        break;
                    case 4:

                        Account account1=new Account("ahmed@gmail.com","1010");
                        s.addAcount(account1);
                        Employee employee=new Employee("ahmad","0945359782","Boss",account1);
                        s.addEmployee(employee);

                        Account account2 =new Account("employee@example.com","securepassword");
                        s.addAcount(account2);
                        Employee employee1 = new Employee("hasan", "092243553", "Director of marketing department", account2);
                        s.addEmployee(employee);

                        System.out.println("enter your email ");
                        String email = input.nextLine();
                        System.out.println("enter your password ");
                        String password = input.nextLine();

                        if(!s.checkAccount(email,password)){
                            System.out.println("enter your name ");
                            String name = input.nextLine();
                            System.out.println("enter your phone number");
                            String phoneNum = input.nextLine();
                            System.out.println("enter your balance");
                            int balance = input.nextInt();
                            System.out.println("enter your passportNum");
                            long passportNum = input.nextLong();
                            Traveler traveler1 = new Traveler(name, phoneNum/*,"3/8/2024"*/, balance, passportNum,s.getLastAdeddAccount());
                            s.addTraveler(traveler1);
                        }

                        break;

                    case 5:
                        System.out.println("enter your email ");
                        String email3 = input.nextLine();
                        System.out.println("enter your password ");
                        String password1 = input.nextLine();
                        //s.checkAccount(email3,password1);
                          if(s.checkAccount(email3,password1)) {
                              System.out.println("Booking process  -> ");
                              System.out.println("enter the flight number you want to book ");
                              int num = input.nextInt();
                              s.bookFlight(num, s.getLastAddedTraveler());
                          }else if (!s.checkAccount(email3,password1)){
                              System.out.println("enter your name ");
                            String name = input.nextLine();
                            System.out.println("enter your phone number");
                            String phoneNum = input.nextLine();
                            System.out.println("enter your balance");
                            int balance = input.nextInt();
                            System.out.println("enter your passportNum");
                            long passportNum = input.nextLong();
                              Traveler traveler=new Traveler(name,phoneNum,balance,passportNum,s.getLastAdeddAccount());
                              s.addTraveler(traveler);
                              System.out.println("enter the flight number you want to book ");
                              int num1 = input.nextInt();
                              s.bookFlight(num1, s.getLastAddedTraveler());

                          }else
                              System.out.println("Input error");

                        break;

                    case 6:

                        if (s.getPayments(s.getLastAddedTraveler().getTravelerId()).isEmpty()) {
                            System.out.println(" There is no data to display");
                        } else
                            s.displayAllPayments();
                        break;
                    case 7:
                        System.out.println("Enter ticket number to cancel a flight : ");
                        int ticketNum = input.nextInt();
                        input.nextLine();
                        s.cancellation(ticketNum);
                        break;
                    case 8:
                        if (s.getCancellations(s.getLastAddedTraveler().getTravelerId()).isEmpty()) {
                            System.out.println(" There is no data to display");
                        } else
                            s.displayAllCancellations();
                        break;
                    case 9:
                        if (s.getBookings(s.getLastAddedTraveler().getTravelerId()).isEmpty()) {
                            System.out.println(" There is no data to display ");
                        } else
                            System.out.println(s.getBookings());
                        break;
                    case 10:
                        System.out.println("Exiting the program.");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            }

        } catch( Exception e3 ) {
                System.out.println( "Exception thrown: " + e3 );
        }





    }
}






