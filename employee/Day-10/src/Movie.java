public class Movie {
    private final int id;
    private final String title;
    private final int durationMinutes;
    public Movie(int id, String title, int durationMinutes) {
        this.id = id; this.title = title; this.durationMinutes = durationMinutes;
    }
    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getDurationMinutes() { return durationMinutes; }
}
