# Flight Booking System

A console application in Java for searching flights, booking a seat and issuing a ticket. Built as university coursework to practise object-oriented programming.

## Features

- View all flights, or search by destination and available seats
- Sort search results by price, ascending or descending
- Create a traveler account with a balance
- Book a flight: checks seats and balance, deducts the price and writes the ticket to `ticket.txt`
- Cancel a booking and get two thirds of the price back
- List payments, bookings and cancellations

Ticket prices depend on the class:

| Class | Price |
|---|---|
| First class | 500 |
| Business class | 300 |
| Economy | 150 |

## OOP concepts used

- **Inheritance**: `Employee` and `Traveler` extend `Person`
- **Encapsulation**: private fields with getters and setters
- **Enum with data**: `FlightCategory` holds the price of each class
- **Composition**: a `Booking` links a `Flight`, `Ticket`, `Payment` and `Traveler`

`Services` holds the main logic, and `Main` runs the menu.

## Run locally

Requires a JDK (11 or later).

```bash
git clone https://github.com/mymona-muhisen/Flight-Booking-System-airport.git
cd Flight-Booking-System-airport
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Known limitations

- Accounts, bookings and payments are kept in memory and are lost when the program closes.
- Sign-in matches the email only; the password is not checked yet.
- Filtering by date returns no results yet.
- The flight list is added to `allFlights.txt` again on every run.

## Author

**Mymona Muhisen** · [GitHub](https://github.com/mymona-muhisen) · [LinkedIn](https://www.linkedin.com/in/mymona-muhisen-812384263)
