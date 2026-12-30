import java.util.*;

public class Booking {

    private Map<String, Seat> seats = new LinkedHashMap<>();

    public Booking() {
        for (int i = 1; i <= 5; i++)
            seats.put("S" + i, new SilverSeat("S" + i));

        for (int i = 1; i <= 5; i++)
            seats.put("G" + i, new GoldSeat("G" + i));
    }

    public void display() {
        System.out.println("\n--- MOVIE SEATS ---");
        for (Seat s : seats.values()) {
            System.out.println(s.getNumber() + " Rs." +
                s.getPrice() + " " +
                (s.isBooked() ? "Booked" : "Available"));
        }
    }

    public void book(String number) throws BookingException {
        Seat s = seats.get(number);
        if (s == null)
            throw new BookingException("Invalid seat!");
        if (s.isBooked())
            throw new BookingException("Already booked!");
        s.setBooked(true);
        System.out.println("Booked! Price: Rs." + s.getPrice());
    }

    public void cancel(String number) throws BookingException {
        Seat s = seats.get(number);
        if (s == null)
            throw new BookingException("Invalid seat!");
        if (!s.isBooked())
            throw new BookingException("Seat not booked!");
        s.setBooked(false);
        System.out.println("Booking cancelled!");
    }
}