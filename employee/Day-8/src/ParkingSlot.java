public class ParkingSlot {
    private final String slotId;
    private final String vehicleType;
    private Vehicle vehicle;
    public ParkingSlot(String slotId, String vehicleType) { this.slotId = slotId; this.vehicleType = vehicleType; }
    public String getSlotId() { return slotId; }
    public boolean isAvailable() { return vehicle == null; }
    public boolean canFit(Vehicle v) { return isAvailable() && vehicleType.equals(v.getVehicleType()); }
    public Vehicle getVehicle() { return vehicle; }
    public void park(Vehicle v) { if (!canFit(v)) throw new IllegalStateException("Slot unavailable or incompatible."); vehicle = v; }
    public Vehicle remove() { Vehicle old = vehicle; vehicle = null; return old; }
}
