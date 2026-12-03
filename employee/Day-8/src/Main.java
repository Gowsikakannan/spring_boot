import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ParkingLot lot = new ParkingLot(3, 3);
        while (true) {
            System.out.println("\\n===== PARKING LOT SYSTEM =====");
            System.out.println("1. Park Vehicle\\n2. Remove Vehicle\\n3. Display Slots\\n4. Display Parked Vehicles\\n5. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        System.out.print("Vehicle number: "); String number = sc.nextLine();
                        System.out.print("Vehicle type (1-Car, 2-Bike): "); String type = sc.nextLine().trim();
                        Vehicle v;
                        if (type.equals("1")) v = new Car(number); else if (type.equals("2")) v = new Bike(number); else { System.out.println("Invalid vehicle type."); break; }
                        ParkingTicket ticket = lot.parkVehicle(v);
                        System.out.println("Parked successfully! Ticket: " + ticket.getTicketId() + " | Slot: " + ticket.getSlot().getSlotId() + " | Entry: " + ticket.getEntryTime()); break;
                    case "2":
                        System.out.print("Vehicle number: "); System.out.printf("Vehicle removed. Fee: Rs. %.2f%n", lot.removeVehicle(sc.nextLine())); break;
                    case "3": lot.displaySlots(); break;
                    case "4": lot.displayParkedVehicles(); break;
                    case "5": System.out.println("Thank you!"); sc.close(); return;
                    default: System.out.println("Choose a number from 1 to 5.");
                }
            } catch (IllegalArgumentException | IllegalStateException ex) { System.out.println("Error: " + ex.getMessage()); }
        }
    }
}
