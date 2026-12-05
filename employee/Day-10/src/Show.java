import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Show {
    private final int id;
    private final Movie movie;
    private final LocalDateTime showTime;
    private final List<Seat> seats = new ArrayList<>();

    public Show(int id, Movie movie, LocalDateTime showTime, int seatCount) {
        this.id = id; this.movie = movie; this.showTime = showTime;
        for (int i = 1; i <= seatCount; i++) seats.add(new Seat("S" + i));
    }
    public int getId() { return id; }
    public Movie getMovie() { return movie; }
    public LocalDateTime getShowTime() { return showTime; }
    public List<Seat> getSeats() { return Collections.unmodifiableList(seats); }
    public Seat findSeat(String number) {
        for (Seat seat : seats)
            if (seat.getSeatNumber().equalsIgnoreCase(number)) return seat;
        return null;
    }
}
