// package Hotel_Booking_and_Customer_Management_Analyzer;

import java.security.KeyStore.Entry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Hotel_Booking_Analyzer {
    public static void main(String[] args) {
        ArrayList<Booking> bookings = new ArrayList<>();

        bookings.add(new Booking(101, "Rahul", "Deluxe", 3, 2500));
        bookings.add(new Booking(102, "Amit", "Standard", 2, 1500));
        bookings.add(new Booking(103, "Priya", "Suite", 4, 5000));
        bookings.add(new Booking(104, "Sneha", "Deluxe", 2, 2500));
        bookings.add(new Booking(105, "Karan", "Standard", 5, 1500));
        bookings.add(new Booking(106, "Neha", "Suite", 3, 5000));
        bookings.add(new Booking(107, "Rohit", "Deluxe", 1, 2500));
        bookings.add(new Booking(108, "Pooja", "Standard", 3, 1500));
        bookings.add(new Booking(109, "Sagar", "Suite", 2, 5000));
        bookings.add(new Booking(110, "Meera", "Deluxe", 4, 2500));

        // 1. Display all booking details.
        System.out.println("\nDisplay all booking details.");
        for (Booking bk : bookings)
            System.out.println(bk);

        // 2. Store customer names and their total booking amounts in a HashMap. (Amount
        // = nights × price per night.)
        HashMap<String, Integer> nameAmount = new HashMap<>();
        for (Booking bk : bookings)
            nameAmount.put(bk.customerName, (int) (bk.nights * bk.pricePerNight));

        System.out.println("\nStore customer names and their total booking amounts in a HashMap.");
        for (Map.Entry<String, Integer> entry : nameAmount.entrySet())
            System.out.println(entry.getKey() + " : " + entry.getValue());

        // 3. Display bookings where the total amount is greater than ₹10,000.
        System.out.println("\nDisplay bookings where the total amount is greater than ₹10,000.");
        for (Booking bk : bookings) {
            double totalPrice = bk.nights * bk.pricePerNight;

            if (totalPrice > 10000) {
                System.out.println(bk);
            }

            // if ((int)(bk.nights * bk.pricePerNight) > 10000) {
            //     System.out.println(bk);
            // }
        }


        // 4. Calculate total hotel revenue.
        double totalRevenue = 0;
        for (Booking bk : bookings) {
            totalRevenue +=  bk.nights * bk.pricePerNight;
        }
        System.out.println(totalRevenue);


        // 5. Find the customer with the highest total booking amount.
        double highestBookingAmount = Double.MIN_VALUE;
        String customerName = "";

        for (Booking bk : bookings) {
            double totalAmount = bk.nights * bk.pricePerNight;
            if (totalAmount > highestBookingAmount) {
                highestBookingAmount = totalAmount;
                customerName = bk.customerName;
            }
        }
        System.out.println("\nHighest Booking: " + customerName);
        System.out.println("Total Amount: ₹" + highestBookingAmount);


        // 6. Count bookings for each room type using HashMap.
        HashMap<String, Integer> countRoom = new HashMap<>();
        for (Booking bk : bookings) {
            countRoom.put(bk.roomType, countRoom.getOrDefault(bk.roomType, 0) + 1);
        }

        System.out.println("\nCount bookings for each room type.");
        for (Map.Entry<String, Integer> entry : countRoom.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        // 7. Calculate total nights booked for each room type.
        HashMap<String, Integer> totalNight = new HashMap<>();

        for (Booking bk : bookings) {
            totalNight.put(
                bk.roomType, 
                totalNight.getOrDefault(bk.roomType, 0) + bk.nights
            );
        }

        System.out.println("\nTotal nights booked for each room type.");
        for (Map.Entry<String, Integer> entry : totalNight.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        // 8. Find the room type with the highest total revenue.
        HashMap<String, Double> roomRevenue = new HashMap<>();

        for (Booking bk : bookings) {
            double totalRev = bk.nights * bk.pricePerNight;
            
            roomRevenue.put(
                bk.roomType, 
                roomRevenue.getOrDefault(bk.roomType, 0.0) + totalRev
            );
        }

        System.out.println();
        double highTotalRev = Double.MIN_VALUE;
        String roomType = "";
        
        for (Map.Entry<String, Double> entry : roomRevenue.entrySet()) {
            if (entry.getValue() > highTotalRev) {
                highTotalRev = entry.getValue();
                roomType = entry.getKey();
            }
        }
        System.out.println("\nHighest Room Type: " + roomType);
        System.out.println("Highest Total Revenue: ₹" + highTotalRev);
        

        // 9. Find all unique room types using HashSet.
        HashSet<String> unique = new HashSet<>();
        for (Booking bk : bookings) {
            unique.add(bk.roomType);
        }

        System.out.println("\nUnique Room Type : " + unique);
        System.out.println("Count of Unique Rooms : " + unique.size());

        // 10. Sort bookings by total booking amount in descending order and display the top 3 bookings.
        bookings.sort(new Comparator<Booking>() {
            @Override
            public int compare(Booking b1, Booking b2) {
                double amount1 = b1.nights * b1.pricePerNight;
                double amount2 = b2.nights * b2.pricePerNight; 
                return Double.compare(amount2, amount1);
            }
        });

        System.out.println();
        int count = 0;
        for (Booking bk : bookings) {
            if (count < 3) {
                System.out.println(bk);
                count++;
            }
        }

    }
}
