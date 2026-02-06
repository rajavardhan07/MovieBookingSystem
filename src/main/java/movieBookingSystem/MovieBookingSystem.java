package movieBookingSystem;

import java.util.*;
import java.util.stream.Collectors;

public class MovieBookingSystem {

    private List<Movie> movies = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    private int bookingId = 1;

    public static void main(String[] args) {
        new MovieBookingSystem().start();
    }

    private void start() {
        loadData();
        User user = new User(1, "Rajavardhan");

        while (true) {
            System.out.println("\n1. View Movies");
            System.out.println("2. Book Ticket");
            System.out.println("3. My Bookings");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> showMovies();
                case 2 -> bookTicket(user);
                case 3 -> showBookings(user);
                case 4 -> {
                    System.out.println("Thank you!");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    /* ---------------- CORE METHODS ---------------- */

    private void showMovies() {
        movies.forEach(System.out::println);
    }

    private void bookTicket(User user) {
        showMovies();
        System.out.print("Enter Movie ID: ");
        int movieId = sc.nextInt();

        Optional<Movie> movieOpt = movies.stream()
                .filter(m -> m.getId() == movieId)
                .findFirst();

        if (movieOpt.isEmpty()) {
            System.out.println("Movie not found");
            return;
        }

        Movie movie = movieOpt.get();
        movie.getShows().forEach(System.out::println);

        System.out.print("Enter Show ID: ");
        int showId = sc.nextInt();

        Optional<Show> showOpt = movie.getShows().stream()
                .filter(s -> s.getId() == showId)
                .findFirst();

        if (showOpt.isEmpty()) {
            System.out.println("Show not found");
            return;
        }

        Show show = showOpt.get();
        show.showAvailableSeats();

        System.out.print("Enter Seat Number: ");
        int seatNo = sc.nextInt();

        Optional<Seat> seatOpt = show.bookSeat(seatNo);

        if (seatOpt.isPresent()) {
            Booking booking = new Booking(bookingId++, user, movie, show, seatOpt.get());
            bookings.add(booking);
            System.out.println("\n✅ Booking Successful");
            System.out.println(booking);
        } else {
            System.out.println("❌ Seat unavailable");
        }
    }

    private void showBookings(User user) {
        List<Booking> userBookings = bookings.stream()
                .filter(b -> b.getUser().equals(user))
                .toList();

        if (userBookings.isEmpty()) {
            System.out.println("No bookings found");
            return;
        }

        userBookings.forEach(System.out::println);
    }

    /* ---------------- SAMPLE DATA ---------------- */

    private void loadData() {

        // English Movies
        Movie m1 = new Movie(1, "Inception", "Sci-Fi");
        Movie m2 = new Movie(2, "Interstellar", "Sci-Fi");

        m1.addShow(new Show(1, "10:00 AM", 10));
        m1.addShow(new Show(2, "2:00 PM", 10));
        m1.addShow(new Show(3, "6:00 PM", 10));
        m1.addShow(new Show(4, "10:00 PM", 10));

        m2.addShow(new Show(5, "9:00 AM", 10));
        m2.addShow(new Show(6, "1:00 PM", 10));
        m2.addShow(new Show(7, "5:00 PM", 10));
        m2.addShow(new Show(8, "9:00 PM", 10));

        // Telugu Movies
        Movie t1 = new Movie(3, "Baahubali", "Telugu Epic");
        Movie t2 = new Movie(4, "RRR", "Telugu Action");
        Movie t3 = new Movie(5, "Pushpa", "Telugu Action");
        Movie t4 = new Movie(6, "Ala Vaikunta Puramulo", "Telugu Drama");
        Movie t5 = new Movie(7, "Jersey", "Telugu Sports Drama");

        t1.addShow(new Show(9, "9:00 AM", 10));
        t1.addShow(new Show(10, "12:30 PM", 10));
        t1.addShow(new Show(11, "4:00 PM", 10));
        t1.addShow(new Show(12, "8:00 PM", 10));

        t2.addShow(new Show(13, "10:00 AM", 10));
        t2.addShow(new Show(14, "1:30 PM", 10));
        t2.addShow(new Show(15, "5:30 PM", 10));
        t2.addShow(new Show(16, "9:30 PM", 10));

        t3.addShow(new Show(17, "9:30 AM", 10));
        t3.addShow(new Show(18, "1:00 PM", 10));
        t3.addShow(new Show(19, "4:30 PM", 10));
        t3.addShow(new Show(20, "8:30 PM", 10));

        t4.addShow(new Show(21, "10:30 AM", 10));
        t4.addShow(new Show(22, "2:00 PM", 10));
        t4.addShow(new Show(23, "6:00 PM", 10));
        t4.addShow(new Show(24, "10:00 PM", 10));

        t5.addShow(new Show(25, "8:30 AM", 10));
        t5.addShow(new Show(26, "12:00 PM", 10));
        t5.addShow(new Show(27, "3:30 PM", 10));
        t5.addShow(new Show(28, "7:30 PM", 10));

        movies.add(m1);
        movies.add(m2);
        movies.add(t1);
        movies.add(t2);
        movies.add(t3);
        movies.add(t4);
        movies.add(t5);
    }

}

