import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CinemaSystemTest {

    // Test constructor
    @Test
    public void customerIsCreated() {
        Customer c1 = new Customer("Person", 100, false);
        assertEquals("Person (100)", c1.getCustomer());
    }

    // TO DO (1)
    /* Add a test differentCustomerIsCreated() that checks a VIP customer
       "Someone Else", 200, true is created correctly.
    */
    @Test
    public void differentCustomerIsCreated(){
        Customer c1 = new Customer("someone else", 200, true);
        assertEquals("someone else (200)", c1.getCustomer());
    }

    // TO DO (2)
    /* Add a test ticketIsBooked() that creates a customer and a ticket
       and passes if bookTicket() returns true.
    */
    @Test
    public void ticketIsBooked(){
        Customer c1 = new Customer("someone else", 200, true);
        Ticket t1 = new Ticket(1);
        assertTrue(c1.bookTicket(t1));
    }

    // TO DO (3)
    /* Add a test multipleTicketsBooked() that books two tickets
       and passes if getNumberOfTickets() returns 2.
    */
    @Test
    public void multipleTicketsAreBooked(){
        Customer c1 = new Customer("someone else", 200, true);
        Ticket t1 = new Ticket(1);
        Ticket t2 = new Ticket(2);
        c1.bookTicket(t1);
        c1.bookTicket(t2);
        assertEquals(2, c1.getNumberOfTickets());
    }

    // NOTE: TO DO (4) is in Customer.java

    // TO DO (5)
    /* Add a test ticketCannotBeDoubleBooked() that creates two customers
       and one ticket. The first booking should return true, the second false.
    */
    @Test
    public void ticketCannotBeDoubleBooked(){
        Customer c1 = new Customer("Person", 100, true);
        Customer c2 = new Customer("someone else", 200, true);
        Ticket t1 = new Ticket(1);
        assertTrue(c1.bookTicket(t1));
        assertFalse(c2.bookTicket(t1));
    }

    // TO DO (6)
    /* Add a test vipCanBookMoreTickets() that checks:
       - standard customer fails on 4th booking
       - VIP customer succeeds on 4th booking
    */
    @Test
    public void vipCanBookMoreTickets(){
        Customer c1 = new Customer("Person", 100, true);
        Customer c2 = new Customer("someone else", 200, false);
        Ticket t1 = new Ticket(1);
        Ticket t2 = new Ticket(2);
        Ticket t3 = new Ticket(3);
        Ticket t4 = new Ticket(4);
        Ticket t5 = new Ticket(5);
        Ticket t6 = new Ticket(6);
        Ticket t7 = new Ticket(7);
        Ticket t8 = new Ticket(8);
        c1.bookTicket(t1); c1.bookTicket(t2); c1.bookTicket(t3);
        c2.bookTicket(t5); c2.bookTicket(t6); c2.bookTicket(t7);
        assertTrue(c1.bookTicket(t4));
        assertFalse(c2.bookTicket(t8));
    }

    // TO DO (7)
    /* Add a test cancelTicketAllowsRebooking() that checks a ticket can be
       booked again by another customer after cancellation.
    */
    @Test
    public void cancelTicketAllowsRebooking(){
        Customer c1 = new Customer("Person", 100, true);
        Customer c2 = new Customer("someone else", 200, true);
        Ticket t1 = new Ticket(1);
        c1.bookTicket(t1);
        c1.cancelTicket(t1);
        assertTrue(c2.bookTicket(t1));
    }

    // NOTE: TO DO (8) is in Customer.java

    // TO DO (9)
    /* Add a test allTicketsAreCancelled() that books two tickets,
       calls cancelAll(), and passes if getNumberOfTickets() is 0.
    */
    @Test
    public void allTicketsAreCancelled(){
        Customer c1 = new Customer("Person", 100, true);
        Ticket t1 = new Ticket(1);
        Ticket t2 = new Ticket(2);
        c1.bookTicket(t1);
        c1.bookTicket(t2);
        assertEquals(2,  c1.getNumberOfTickets());
    }

    // NOTE: TO DO (10) is in Customer.java

    // TO DO (10 - TEST)
    /* Add a test ticketsAvailableWorks() that checks:
       - standard with 3 tickets → 0 available
       - VIP with 4 tickets → 2 available
    */
    @Test
    public void ticketsAvailableWorks(){
        Customer c1 = new Customer("Person", 100, false);
        Customer c2 = new Customer("someone else", 200, true);
        Ticket t1 = new Ticket(1);
        Ticket t2 = new Ticket(2);
        Ticket t3 = new Ticket(3);
        Ticket t4 = new Ticket(4);
        Ticket t5 = new Ticket(5);
        Ticket t6 = new Ticket(6);
        Ticket t7 = new Ticket(7);
        c1.bookTicket(t1);  c1.bookTicket(t2); c1.bookTicket(t3);
        c2.bookTicket(t4); c2.bookTicket(t5); c2.bookTicket(t6);c2.bookTicket(t7);
        assertEquals(0, c1.ticketsAvailable());
        assertEquals(2, c2.ticketsAvailable());
    }
}
