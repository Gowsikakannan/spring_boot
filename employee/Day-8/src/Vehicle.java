public abstract class Vehicle {
    private final String vehicleNumber;
    protected Vehicle(String vehicleNumber) {
        if (vehicleNumber == null || vehicleNumber.isBlank()) throw new IllegalArgumentException("Vehicle number is required.");
        this.vehicleNumber = vehicleNumber.trim().toUpperCase();
    }
    public String getVehicleNumber() { return vehicleNumber; }
    public abstract String getVehicleType();
}
