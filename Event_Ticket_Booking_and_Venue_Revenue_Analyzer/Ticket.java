// package Event_Ticket_Booking_and_Venue_Revenue_Analyzer;

public class Ticket {
    int ticketId;
    String customerName;
    String eventName;
    String venue;
    String ticketType;
    int ticketsBooked;
    double pricePerTicket;

    public Ticket(int ticketId, String customerName, String eventName, String venue, String ticketType,
            int ticketsBooked, double pricePerTicket) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.eventName = eventName;
        this.venue = venue;
        this.ticketType = ticketType;
        this.ticketsBooked = ticketsBooked;
        this.pricePerTicket = pricePerTicket;
    }

    @Override
    public String toString() {
        return "Ticket [ticketId=" + ticketId + ", customerName=" + customerName + ", eventName=" + eventName
                + ", venue=" + venue + ", ticketType=" + ticketType + ", ticketsBooked=" + ticketsBooked
                + ", pricePerTicket=" + pricePerTicket + "]";
    }
}