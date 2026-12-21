// package Hotel_Booking_and_Customer_Management_Analyzer;

public class Booking {
    int bookingId;
    String customerName;
    String roomType;
    int nights;
    double pricePerNight;

    public Booking(int bookingId, String customerName, String roomType, int nights, double pricePerNight) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomType = roomType;
        this.nights = nights;
        this.pricePerNight = pricePerNight;
    }

    @Override
    public String toString() {
        return "Booking [bookingId=" + bookingId + ", customerName=" + customerName + ", roomType=" + roomType
                + ", nights=" + nights + ", pricePerNight=" + pricePerNight + "]";
    }
}
