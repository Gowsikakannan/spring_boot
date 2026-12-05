public class Seat {
    private final String seatNumber;
    private boolean booked;
    public Seat(String seatNumber) { this.seatNumber = seatNumber; }
    public String getSeatNumber() { return seatNumber; }
    public boolean isBooked() { return booked; }
    public void book() { booked = true; }
}
