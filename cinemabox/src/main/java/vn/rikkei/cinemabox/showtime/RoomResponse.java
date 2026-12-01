package vn.rikkei.cinemabox.showtime;

public class RoomResponse {

    private Long id;
    private String name;
    private Integer totalSeats;
    private long showtimeCount;

    public RoomResponse(Long id, String name, Integer totalSeats, long showtimeCount) {
        this.id = id;
        this.name = name;
        this.totalSeats = totalSeats;
        this.showtimeCount = showtimeCount;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Integer getTotalSeats() { return totalSeats; }
    public long getShowtimeCount() { return showtimeCount; }
}
