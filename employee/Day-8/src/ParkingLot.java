import java.util.*;
public class ParkingLot {
    private final List<ParkingSlot> slots = new ArrayList<>();
    private final Map<String, ParkingTicket> activeTickets = new LinkedHashMap<>();
    public ParkingLot(int carCount, int bikeCount) {
        for (int i=1; i<=carCount; i++) slots.add(new ParkingSlot(String.format("C%02d", i), "CAR"));
        for (int i=1; i<=bikeCount; i++) slots.add(new ParkingSlot(String.format("B%02d", i), "BIKE"));
    }
    public ParkingTicket parkVehicle(Vehicle v) {
        String number = v.getVehicleNumber();
        if (activeTickets.containsKey(number)) throw new IllegalArgumentException("Vehicle is already parked.");
        for (ParkingSlot slot : slots) if (slot.canFit(v)) {
            slot.park(v); ParkingTicket ticket = new ParkingTicket(v, slot); activeTickets.put(number, ticket); return ticket;
        }
        throw new IllegalStateException("No available slot for " + v.getVehicleType() + ".");
    }
    public double removeVehicle(String number) {
        ParkingTicket ticket = activeTickets.remove(number.trim().toUpperCase());
        if (ticket == null) throw new IllegalArgumentException("Vehicle not found.");
        double fee = ticket.calculateFee(); ticket.getSlot().remove(); return fee;
    }
    public void displaySlots() {
        System.out.println("\\n--- SLOT STATUS ---");
        for (ParkingSlot s : slots) System.out.println(s.getSlotId() + ": " + (s.isAvailable() ? "AVAILABLE" : "OCCUPIED by " + s.getVehicle().getVehicleNumber()));
    }
    public void displayParkedVehicles() {
        System.out.println("\\n--- PARKED VEHICLES ---");
        if (activeTickets.isEmpty()) { System.out.println("No vehicles parked."); return; }
        for (ParkingTicket t : activeTickets.values()) System.out.println("Ticket: " + t.getTicketId() + " | " + t.getVehicle().getVehicleNumber() + " | " + t.getVehicle().getVehicleType() + " | Slot: " + t.getSlot().getSlotId() + " | Entry: " + t.getEntryTime());
    }
}
