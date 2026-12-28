// package Hotel_Booking_and_Revenue_Management_Analyzer;

public class Booking {
    int bookingId;
    String customerName;
    String roomType;
    String paymentStatus; // – Paid / Pending
    int nights;
    double pricePerNight;
    String city;

    public Booking(int bookingId, String customerName, String roomType, String paymentStatus, int nights,
            double pricePerNight, String city) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomType = roomType;
        this.paymentStatus = paymentStatus;
        this.nights = nights;
        this.pricePerNight = pricePerNight;
        this.city = city;
    }

    @Override
    public String toString() {
        return "Booking [bookingId=" + bookingId + ", customerName=" + customerName + ", roomType=" + roomType
                + ", paymentStatus=" + paymentStatus + ", nights=" + nights + ", pricePerNight=" + pricePerNight
                + ", city=" + city + "]";
    }
}
