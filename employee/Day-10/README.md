# Day-10: Movie Booking System

A console-based Java LLD project.

## Features
- Display sample movies and show times.
- Display seat availability for a selected show.
- Book one or multiple seats.
- Reject invalid, duplicate, or already-booked seats.
- Calculate total ticket cost (Rs. 150 per seat).
- Print booking confirmation and booking history.

## Classes
- `Movie`: movie information.
- `Seat`: seat number and booking status.
- `Show`: movie show, time, and seats.
- `Booking`: booking details.
- `MovieBookingSystem`: booking operations and validation.
- `Main`: console menu.

## Run with Java 17+
Open terminal in the `src` folder:

```powershell
javac *.java
java Main
```

## Note
This learning version uses sample data and in-memory storage. All bookings reset when the program exits.
