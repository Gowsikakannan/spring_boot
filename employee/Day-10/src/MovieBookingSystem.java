import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MovieBookingSystem {
    private static final double TICKET_PRICE = 150.0;
    private final List<Movie> movies = new ArrayList<>();
    private final List<Show> shows = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();
    private int nextBookingId = 1001;

    public MovieBookingSystem() {
        movies.add(new Movie(1, "Interstellar", 169));
        movies.add(new Movie(2, "Inception", 148));
        movies.add(new Movie(3, "The Dark Knight", 152));
        LocalDateTime now = LocalDateTime.now();
        shows.add(new Show(1, movies.get(0), now.plusHours(2), 10));
        shows.add(new Show(2, movies.get(1), now.plusHours(4), 10));
        shows.add(new Show(3, movies.get(2), now.plusHours(6), 10));
    }

    public List<Show> getShows() { return shows; }

    public void displayShows() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy hh:mm a");
        System.out.println("\nAvailable movies and shows:");
        for (Show s : shows)
            System.out.printf("Show %d | %s | %d min | %s%n", s.getId(),
                s.getMovie().getTitle(), s.getMovie().getDurationMinutes(),
                s.getShowTime().format(format));
    }

    public void displaySeats(Show show) {
        System.out.println("\nSeats: A = Available, B = Booked");
        for (Seat seat : show.getSeats())
            System.out.print(seat.getSeatNumber() + "[" + (seat.isBooked() ? "B" : "A") + "]  ");
        System.out.println();
    }

    public Booking bookSeats(int showId, String customer, List<String> requested) {
        Show show = null;
        for (Show s : shows) if (s.getId() == showId) show = s;
        if (show == null) throw new IllegalArgumentException("Invalid show ID.");
        if (customer == null || customer.trim().isEmpty())
            throw new IllegalArgumentException("Customer name cannot be empty.");
        if (requested == null || requested.isEmpty())
            throw new IllegalArgumentException("Select at least one seat.");

        List<Seat> selected = new ArrayList<>();
        List<String> names = new ArrayList<>();
        for (String raw : requested) {
            String name = raw.trim().toUpperCase();
            if (names.contains(name)) throw new IllegalArgumentException("Duplicate seat: " + name);
            Seat seat = show.findSeat(name);
            if (seat == null) throw new IllegalArgumentException("Seat does not exist: " + name);
            if (seat.isBooked()) throw new IllegalArgumentException("Seat already booked: " + name);
            selected.add(seat);
            names.add(name);
        }
        // Mark seats only after all requested seats have passed validation.
        for (Seat seat : selected) seat.book();

        Booking booking = new Booking(nextBookingId++, customer.trim(), show, names,
                                      TICKET_PRICE * selected.size());
        bookings.add(booking);
        return booking;
    }

    public void displayConfirmation(Booking b) {
        System.out.println("\n===== BOOKING CONFIRMED =====");
        System.out.println("Booking ID: " + b.getBookingId());
        System.out.println("Customer: " + b.getCustomerName());
        System.out.println("Movie: " + b.getShow().getMovie().getTitle());
        System.out.println("Seats: " + b.getSeatNumbers());
        System.out.printf("Total: Rs. %.2f%n", b.getTotalAmount());
        System.out.println("============================");
    }

    public void displayBookingHistory() {
        if (bookings.isEmpty()) { System.out.println("No bookings yet."); return; }
        for (Booking b : bookings)
            System.out.printf("ID: %d | %s | %s | Seats: %s | Rs. %.2f%n",
                b.getBookingId(), b.getCustomerName(), b.getShow().getMovie().getTitle(),
                b.getSeatNumbers(), b.getTotalAmount());
    }
}
