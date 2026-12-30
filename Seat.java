public abstract class Seat {
    private String number;
    private boolean booked = false;

    public Seat(String number) {
        this.number = number;
    }

    public String getNumber() {
        return number;
    }

    public boolean isBooked() {
        return booked;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }

    public abstract int getPrice();
}