public class Customer {

    private String name;
    private int customerId;
    private boolean vip;

    private Ticket[] tickets;
    private int numberOfTickets;

    private static final int MAX_TICKETS = 6;

    public Customer(String name, int customerId, boolean vip) {
        this.name = name;
        this.customerId = customerId;
        this.vip = vip;
        this.tickets = new Ticket[MAX_TICKETS];
        this.numberOfTickets = 0;
    }

    public String getCustomer() {
        return name + " (" + customerId + ")";
    }

    public boolean isVip() {
        return vip;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    // TO DO (4)
    /* Update this method so that:
       - a ticket already booked cannot be booked again
       - standard customers can book max 3 tickets
       - VIP customers can book max 6 tickets
       - when successful, the ticket is stored, marked as booked,
         and numberOfTickets is incremented
       - return true if successful, false otherwise
    */
    public boolean bookTicket(Ticket ticket) {

        // If the ticket is already booked, do not book again
        if (ticket.isBooked()) {
            return false;
        }

        // Work out the maximum allowed tickets
        int maxTickets;
        if (vip) {
            maxTickets = MAX_TICKETS; // 6
        } else {
            maxTickets = 3;
        }

        // Check the customer has not reached the limit
        if (numberOfTickets >= maxTickets) {
            return false;
        }

        // Find an empty slot and store the ticket
        for (int i = 0; i < MAX_TICKETS; i++) {
            if (tickets[i] == null) {
                tickets[i] = ticket;
                numberOfTickets++;
                ticket.bookSeat();
                return true;
            }
        }

        return false;
    }


    // Cancel a single ticket
    public boolean cancelTicket(Ticket ticket) {
        for (int i = 0; i < MAX_TICKETS; i++) {
            if (tickets[i] != null &&
                    tickets[i].getSeatNumber() == ticket.getSeatNumber()) {

                tickets[i] = null;
                numberOfTickets--;
                ticket.cancelBooking();
                return true;
            }
        }
        return false;
    }

    // TO DO (8)
    /* Provide code for this method to cancel ALL tickets booked by the customer
       and reset numberOfTickets to 0.
    */
    public void cancelAll() {
        for (int i = 0; i < MAX_TICKETS; i++) {
            if (tickets[i] != null) {
                tickets[i].cancelBooking();
                tickets[i] = null;
            }
        }
        numberOfTickets = 0;
    }

    // TO DO (10)
    /* Provide code for this method that returns how many MORE tickets the customer
       is allowed to book based on VIP status and current bookings.
       - standard max = 3
       - VIP max = 6
    */
    public int ticketsAvailable() {
        int max = vip ? MAX_TICKETS : 3;
        return max - numberOfTickets;
    }

}
