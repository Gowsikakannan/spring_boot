import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Booking {
    private final int bookingId;
    private final String customerName;
    private final Show show;
    private final List<String> seatNumbers;
    private final double totalAmount;
    private final LocalDateTime bookingTime;

    public Booking(int id, String customer, Show show, List<String> seats, double amount) {
        this.bookingId = id; this.customerName = customer; this.show = show;
        this.seatNumbers = new ArrayList<>(seats); this.totalAmount = amount;
        this.bookingTime = LocalDateTime.now();
    }
    public int getBookingId() { return bookingId; }
    public String getCustomerName() { return customerName; }
    public Show getShow() { return show; }
    public List<String> getSeatNumbers() { return Collections.unmodifiableList(seatNumbers); }
    public double getTotalAmount() { return totalAmount; }
    public LocalDateTime getBookingTime() { return bookingTime; }
}
