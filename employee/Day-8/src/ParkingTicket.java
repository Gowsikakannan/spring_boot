import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class ParkingTicket {
    private static int nextId = 1001;
    private final int ticketId = nextId++;
    private final Vehicle vehicle;
    private final ParkingSlot slot;
    private final LocalDateTime entryTime = LocalDateTime.now();
    public ParkingTicket(Vehicle vehicle, ParkingSlot slot) { this.vehicle = vehicle; this.slot = slot; }
    public int getTicketId() { return ticketId; }
    public Vehicle getVehicle() { return vehicle; }
    public ParkingSlot getSlot() { return slot; }
    public String getEntryTime() { return entryTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")); }
    public double calculateFee() {
        long minutes = Math.max(1, Duration.between(entryTime, LocalDateTime.now()).toMinutes());
        long hours = Math.max(1, (long)Math.ceil(minutes / 60.0));
        return hours * (vehicle.getVehicleType().equals("CAR") ? 30.0 : 15.0);
    }
}
