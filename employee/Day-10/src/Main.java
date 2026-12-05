import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static Show findShow(MovieBookingSystem system, int id) {
        for (Show s : system.getShows()) if (s.getId() == id) return s;
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MovieBookingSystem system = new MovieBookingSystem();
        while (true) {
            System.out.println("\n===== MOVIE BOOKING SYSTEM =====");
            System.out.println("1. View movies and shows");
            System.out.println("2. View available seats");
            System.out.println("3. Book tickets");
            System.out.println("4. View booking history");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice;
            try { choice = Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid option."); continue; }

            try {
                switch (choice) {
                    case 1:
                        system.displayShows();
                        break;
                    case 2: {
                        system.displayShows();
                        System.out.print("Enter show ID: ");
                        Show s = findShow(system, Integer.parseInt(sc.nextLine().trim()));
                        if (s == null) System.out.println("Invalid show ID.");
                        else system.displaySeats(s);
                        break;
                    }
                    case 3: {
                        system.displayShows();
                        System.out.print("Enter show ID: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        Show s = findShow(system, id);
                        if (s == null) { System.out.println("Invalid show ID."); break; }
                        system.displaySeats(s);
                        System.out.print("Customer name: ");
                        String customer = sc.nextLine();
                        System.out.print("Seat numbers separated by commas (e.g. S1,S2): ");
                        String[] seats = sc.nextLine().split(",");
                        Booking b = system.bookSeats(id, customer, Arrays.asList(seats));
                        system.displayConfirmation(b);
                        break;
                    }
                    case 4:
                        system.displayBookingHistory();
                        break;
                    case 5:
                        System.out.println("Thank you!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Choose a number from 1 to 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Booking failed: " + e.getMessage());
            }
        }
    }
}
