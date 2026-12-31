// package Flight_Booking_and_Airline_Revenue_Analyzer;

public class Flight {
    int bookingId;
    String passengerName;
    String airline;
    String source;
    String destination;
    String seatClass;
    int passengers;
    double ticketPrice;

    public Flight(int bookingId, String passengerName, String airline, String source, String destination,
            String seatClass, int passengers, double ticketPrice) {
        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.airline = airline;
        this.source = source;
        this.destination = destination;
        this.seatClass = seatClass;
        this.passengers = passengers;
        this.ticketPrice = ticketPrice;
    }

    @Override
    public String toString() {
        return "Flight [bookingId=" + bookingId + ", passengerName=" + passengerName + ", airline=" + airline
                + ", source=" + source + ", destination=" + destination + ", seatClass=" + seatClass + ", passengers="
                + passengers + ", ticketPrice=" + ticketPrice + "]";
    }

}
