public class Ticket {

    private int seatNumber;
    private boolean booked;

    public Ticket(int seatNumber) {
        this.seatNumber = seatNumber;
        this.booked = false;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return booked;
    }

    public void bookSeat() {
        booked = true;
    }

    public void cancelBooking() {
        booked = false;
    }

    public String toString() {
        return "Seat " + seatNumber;
    }
}
