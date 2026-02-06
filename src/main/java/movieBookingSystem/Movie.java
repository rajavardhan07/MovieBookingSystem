package movieBookingSystem;

import java.util.*;

class Movie {
    private int id;
    private String name;
    private String genre;
    private List<Show> shows = new ArrayList<>();

    public Movie(int id, String name, String genre) {
        this.id = id;
        this.name = name;
        this.genre = genre;
    }

    public int getId() {
        return id;
    }

    public List<Show> getShows() {
        return shows;
    }

    public void addShow(Show show) {
        shows.add(show);
    }

    @Override
    public String toString() {
        return id + ". " + name + " (" + genre + ")";
    }
}

/* ---------------- SHOW ---------------- */

class Show {
    private int id;
    private String time;
    private Map<Integer, Seat> seats = new HashMap<>();

    public Show(int id, String time, int seatCount) {
        this.id = id;
        this.time = time;
        for (int i = 1; i <= seatCount; i++) {
            seats.put(i, new Seat(i));
        }
    }

    public int getId() {
        return id;
    }

    public Optional<Seat> bookSeat(int seatNo) {
        Seat seat = seats.get(seatNo);
        if (seat != null && !seat.isBooked()) {
            seat.book();
            return Optional.of(seat);
        }
        return Optional.empty();
    }

    public void showAvailableSeats() {
        seats.values().stream()
                .filter(seat -> !seat.isBooked())
                .forEach(System.out::println);
    }

    @Override
    public String toString() {
        return "Show ID: " + id + " | Time: " + time;
    }
}

/* ---------------- SEAT ---------------- */

class Seat {
    private int number;
    private boolean booked;

    public Seat(int number) {
        this.number = number;
    }

    public boolean isBooked() {
        return booked;
    }

    public void book() {
        booked = true;
    }

    @Override
    public String toString() {
        return "Seat " + number + (booked ? " [BOOKED]" : " [AVAILABLE]");
    }
}
