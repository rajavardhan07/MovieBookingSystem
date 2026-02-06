package movieBookingSystem;

import java.time.LocalDateTime;

class User {
    private int id;
    private String name;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Booking {
    private int bookingId;
    private User user;
    private Movie movie;
    private Show show;
    private Seat seat;
    private LocalDateTime bookedAt;

    public Booking(int bookingId, User user, Movie movie, Show show, Seat seat) {
        this.bookingId = bookingId;
        this.user = user;
        this.movie = movie;
        this.show = show;
        this.seat = seat;
        this.bookedAt = LocalDateTime.now();
    }

    public User getUser() {
        return user;
    }

    @Override
    public String toString() {
        return "\nBooking ID: " + bookingId +
                "\nMovie: " + movie +
                "\nShow: " + show +
                "\nSeat: " + seat +
                "\nBooked At: " + bookedAt +
                "\n----------------------";
    }
}
