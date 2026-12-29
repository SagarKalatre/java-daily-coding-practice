// package Hotel_Booking_and_Revenue_Management_Analyzer;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;

public class Hotel_Booking_Analyzer {
    public static void main(String[] args) {
        
        ArrayList<Booking> bookings = new ArrayList<>();

        bookings.add(new Booking(101, "Rahul", "Single", "Paid", 2, 1500, "Pune"));
        bookings.add(new Booking(102, "Priya", "Double", "Pending", 3, 2500, "Mumbai"));
        bookings.add(new Booking(103, "Amit", "Deluxe", "Paid", 5, 4000, "Delhi"));
        bookings.add(new Booking(104, "Sneha", "Suite", "Paid", 2, 6000, "Goa"));
        bookings.add(new Booking(105, "Vikram", "Single", "Pending", 4, 1500, "Nashik"));
        bookings.add(new Booking(106, "Neha", "Double", "Paid", 3, 2500, "Pune"));
        bookings.add(new Booking(107, "Rohit", "Deluxe", "Pending", 2, 4000, "Mumbai"));
        bookings.add(new Booking(108, "Pooja", "Suite", "Paid", 6, 6000, "Jaipur"));
        bookings.add(new Booking(109, "Karan", "Single", "Paid", 1, 1500, "Delhi"));
        bookings.add(new Booking(110, "Anjali", "Double", "Pending", 5, 2500, "Goa"));
        bookings.add(new Booking(111, "Sahil", "Deluxe", "Paid", 3, 4000, "Nashik"));
        bookings.add(new Booking(112, "Meera", "Suite", "Pending", 4, 6000, "Pune"));
        bookings.add(new Booking(113, "Rahul", "Double", "Pending", 3, 2500, "Mumbai"));
        bookings.add(new Booking(114, "Priya", "Suite", "Paid", 2, 6000, "Pune"));

        
        // 1. Display all booking details.
        System.out.println("\nDisplay all booking details.");
        for (Booking bk : bookings) {
            System.out.println(bk);
        }

        
        // 2. Store customer name and total booking amount in a HashMap.
        HashMap<String, Double> nameTotalBook = new HashMap<>();
        for (Booking bk : bookings) {
            nameTotalBook.put(
                bk.customerName, 
                nameTotalBook.getOrDefault(bk.customerName, 0.0) + bk.pricePerNight * bk.nights
            );
        }

        System.out.println("\nCustomer name and total booking amount");
        for (Map.Entry<String, Double> entry : nameTotalBook.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        

        // 3. Display bookings where total amount is greater than ₹10,000.
        System.out.println("\nDisplay bookings where total amount is greater than ₹10,000.");
        for (Booking bk : bookings) {
            double totalAmount = bk.nights * bk.pricePerNight;
            if (totalAmount > 10000) {
                System.out.println(bk);
            }
        }
        

        // 4. Calculate total hotel revenue from Paid bookings only.
        System.out.println("\nTotal hotel revenue from Paid bookings only.");
        double totalRevenue = 0;
        for (Booking bk : bookings) {
            if (bk.paymentStatus.equals("Paid")) {
                totalRevenue += bk.nights * bk.pricePerNight;
            }
        }
        System.out.println("Total hotel revenue : " + totalRevenue);
        

        // 5. Calculate total pending payment amount.
        System.out.println("\nTotal pending payment amount.");
        double total_pending_payment_amount = 0;
        for (Booking bk : bookings) {
            if (bk.paymentStatus.equals("Pending")) {
                total_pending_payment_amount += bk.nights * bk.pricePerNight;
            }
        }
        System.out.println("Total pending payment amount : " + total_pending_payment_amount);
        
        
        // 6. Calculate total revenue for each room type.
        HashMap<String, Double> roomTotalRevenue = new HashMap<>();
        for (Booking bk : bookings) {
            double totalRev = bk.nights * bk.pricePerNight;

            roomTotalRevenue.put(
                bk.roomType, 
                roomTotalRevenue.getOrDefault(bk.roomType, 0.0) + totalRev
            );
        }

        System.out.println("\nTotal revenue for each room type.");
        for (Map.Entry<String, Double> entry : roomTotalRevenue.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        
        // 7. Count bookings for each room type.
        HashMap<String, Integer> roomBookingCount = new HashMap<>();
        for (Booking bk : bookings) {
            roomBookingCount.put(
                bk.roomType, 
                roomBookingCount.getOrDefault(bk.roomType, 0) + 1
            );
        }

        System.out.println("\nCount bookings for each room type.");
        for (Map.Entry<String, Integer> entry : roomBookingCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        
        // 8. Calculate total nights booked for each city.
        HashMap<String, Integer> nightBooking = new HashMap<>();
        for (Booking bk : bookings) {
            nightBooking.put(
                bk.city, 
                nightBooking.getOrDefault(bk.city, 0) + bk.nights
            );
        }

        System.out.println("\nTotal nights booked for each city.");
        for (Map.Entry<String, Integer> entry : nightBooking.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        

        // 9. Find the customer with the highest total booking amount.
        double highestTotalBookingAmt = Double.MIN_VALUE;
        String highestTotalBookingAmtName = "";
        for (Map.Entry<String, Double> entry : nameTotalBook.entrySet()) { 
            if (entry.getValue() > highestTotalBookingAmt) {
                highestTotalBookingAmt = entry.getValue();
                highestTotalBookingAmtName = entry.getKey();
            }
        }
        System.out.println("\nCustomer with the highest total booking amount.");
        System.out.println(highestTotalBookingAmtName + " : " + highestTotalBookingAmt);
        
        
        // 10. Store all unique room types using a HashSet.
        HashSet<String> uniqueRoomType = new HashSet<>();
        for (Booking bk : bookings) {
            uniqueRoomType.add(bk.roomType);
        }
        System.err.println("\nUnique room types : " + uniqueRoomType);
        System.err.println("Unique room count : " + uniqueRoomType.size());

        
        // 11. Find the city with the highest booking revenue.
        HashMap<String, Double> cityTotalRevenue = new HashMap<>();
        for (Booking bk : bookings) {
            double amount = bk.nights * bk.pricePerNight;
            cityTotalRevenue.put(
                bk.city, 
                cityTotalRevenue.getOrDefault(bk.city, 0.0) + amount
            );
        }

        System.out.println("\nCity with the highest booking revenue.");
        double highestBookingRevenue = Double.MIN_VALUE;
        String highestBookingRevenueName = "";
        for (Map.Entry<String, Double> entry : cityTotalRevenue.entrySet()) {
            if (entry.getValue() > highestBookingRevenue) {
                highestBookingRevenue = entry.getValue();
                highestBookingRevenueName = entry.getKey();
            }
        }
        System.out.println(highestBookingRevenueName + " : " + highestBookingRevenue);
        

        // 12. Find the most frequently booked room type.
        HashMap<String, Integer> roomBookCount = new HashMap<>();
        for (Booking bk : bookings) {
            roomBookCount.put(
                bk.roomType, 
                roomBookCount.getOrDefault(bk.roomType, 0) + 1
            );
        }

        String mostBookedRoom = "";
        int highestBookingCount = 0;
        
        for (Map.Entry<String, Integer> entry : roomBookCount.entrySet()) {
            if (entry.getValue() > highestBookingCount) {
                highestBookingCount = entry.getValue();
                mostBookedRoom = entry.getKey();
            }
        }
        
        System.out.println("\nMost frequently booked room type.");
        System.out.println(mostBookedRoom + " : " + highestBookingCount);

        
        // 13. Sort bookings by total booking amount in descending order and display the top 3.
        bookings.sort(new Comparator<Booking>() {
            @Override
            public int compare(Booking b1, Booking b2) {
                return Double.compare(b2.nights * b2.pricePerNight, b1.nights * b1.pricePerNight);
            }
        });

        System.out.println("\nTop 3 bookings by total booking amount.");
        int count = 0;
        for (Booking bk : bookings) {
            if (count < 3) {
                System.out.println(bk);
                count++;
            }
        }
        

        // 14. Find the customer with the highest number of bookings.
        HashMap<String, Integer> customerBookingCount = new HashMap<>();
        for (Booking bk : bookings) {
            customerBookingCount.put(
                bk.customerName, 
                customerBookingCount.getOrDefault(bk.customerName, 0) + 1
            );
        }

        System.out.println("\nCustomer with the highest number of bookings.");
        String highestBookingCustomer = "";
        int highestBookCount = 0;
        for (Map.Entry<String, Integer> entry : customerBookingCount.entrySet()) {
            if (entry.getValue() > highestBookCount) {
                highestBookCount = entry.getValue();
                highestBookingCustomer = entry.getKey();
            }
        }
        System.out.println(highestBookingCustomer + " : " + highestBookCount);

        
        // 15. Find the top 3 customers by total booking amount.
        ArrayList<Map.Entry<String, Double>> customerList = 
                new ArrayList<>(nameTotalBook.entrySet());
    
        customerList.sort(new Comparator<Map.Entry<String, Double>>() {
            @Override
            public int compare(Entry<String, Double> e1, Entry<String, Double> e2) {
                return Double.compare(e2.getValue(), e1.getValue());
            }
        });

        System.out.println("\nTop 3 Customers by Total Booking Amount:");
        for (int i = 0; i < 3 && i < customerList.size(); i++) {
            System.out.println(
                    customerList.get(i).getKey() + " : " +
                    customerList.get(i).getValue()
            );
        }

        
        // Part 1 – Customer-wise analysis
        
        // 1. Find the total number of nights booked by each customer.
        HashMap<String, Integer> customerNights = new HashMap<>();
        for (Booking bk : bookings) {
            customerNights.put(
                bk.customerName, 
                customerNights.getOrDefault(bk.customerName, 0) + bk.nights
            );
        }

        System.out.println("\nTotal number of nights booked by each customer.");
        for (Map.Entry<String, Integer> entry : customerNights.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 2. Display customers who have booked more than one room type.
        HashMap<String, HashSet<String>> customerRooms = new HashMap<>();
        for (Booking bk : bookings) {
            customerRooms.putIfAbsent(
                bk.customerName, new HashSet<>()
            );
            
            customerRooms.get(bk.customerName).add(bk.roomType);
        }

        System.out.println("\nDisplay customers who have booked more than one room type.");
        for (Map.Entry<String, HashSet<String>> entry : customerRooms.entrySet()) {
            if (entry.getValue().size() > 1) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
        
        // 3. Find customers who have both Paid and Pending bookings.
        HashMap<String, HashSet<String>> customerPayments = new HashMap<>();

        for (Booking bk : bookings) {
            customerPayments.putIfAbsent(
                bk.customerName, new HashSet<>()
            );

            customerPayments.get(bk.customerName).add(bk.paymentStatus);
        }

        System.out.println("\nCustomers who have both Paid and Pending bookings.");
        for (Map.Entry<String, HashSet<String>> entry : customerPayments.entrySet()) {
            if (entry.getValue().contains("Paid") && entry.getValue().contains("Pending")) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
        
        // 4. Calculate the average booking amount for each customer.
        HashMap<String, Double> customerTotal = new HashMap<>();
        HashMap<String, Integer> customerCount = new HashMap<>();

        for (Booking bk : bookings) {
            customerTotal.put(
                bk.customerName, 
                customerTotal.getOrDefault(bk.customerName, 0.0) + bk.nights * bk.pricePerNight
            );

            customerCount.put(
                bk.customerName, 
                customerCount.getOrDefault(bk.customerName, 0) + 1
            );
        }

        System.out.println("\nThe average booking amount for each customer.");
        for (Map.Entry<String, Double> entry : customerTotal.entrySet()) {
            double avgBooking = entry.getValue() / customerCount.get(entry.getKey());
            System.out.println(entry.getKey() + " : " + avgBooking);
        }
        
        // 5. Display customers whose average booking amount is greater than ₹5,000.
        System.out.println("\nDisplay customers whose average booking amount is greater than ₹5,000.");
        for (Map.Entry<String, Double> entry : customerTotal.entrySet()) {
            double avgBkAmt = entry.getValue() / customerCount.get(entry.getKey());
            if (avgBkAmt > 5000) {
                System.out.println(entry.getKey() + " : " + avgBkAmt);
            }
        }
        
        
        // Part 2 – Room and city analysis
        
        // 6. Find the room type with the highest total number of booked nights.
        int roomTypeWithHighestTotalNumber = Integer.MIN_VALUE;
        String nameHighestRoomtypeBk = "";
        for (Map.Entry<String, Integer> entry : roomBookingCount.entrySet()) {
            if (entry.getValue() > roomTypeWithHighestTotalNumber) {
                roomTypeWithHighestTotalNumber = entry.getValue();
                nameHighestRoomtypeBk = entry.getKey();
            }
        }
        System.out.println("\nRoom type with the highest total number of booked nights.");
        System.out.println(nameHighestRoomtypeBk + " : " +  roomTypeWithHighestTotalNumber);
        
        // 7. Calculate the average number of nights booked for each room type.
        HashMap<String, Integer> roomNights = new HashMap<>();
        for (Booking bk : bookings) {
            roomNights.put(
                bk.roomType, 
                roomNights.getOrDefault(bk.roomType, 0) + bk.nights
            );
        }

        System.out.println("\nAverage number of nights booked for each room type.");
        for (Map.Entry<String, Integer> entry : roomNights.entrySet()) {
            double avgNumNightBk = (double) entry.getValue() / roomBookingCount.get(entry.getKey());
            System.out.println(entry.getKey() + " : " + avgNumNightBk);
        }
        
        // 8. Display cities having more than 2 bookings.
        HashMap<String, Integer> citiesCount = new HashMap<>();
        for (Booking bk : bookings) {
            citiesCount.put(
                bk.city, 
                citiesCount.getOrDefault(bk.city, 0) + 1
            );
        }

        System.out.println("\nCities having more than 2 bookings.");
        for (Map.Entry<String, Integer> entry : citiesCount.entrySet()) {
            if (entry.getValue() > 2) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
        
        // 9. Find the city with the highest number of bookings.
        int cityHighestBk = Integer.MIN_VALUE;
        String nameOfCityHighBk = "";
        for (Map.Entry<String, Integer> entry : citiesCount.entrySet()) {
            if (entry.getValue() > cityHighestBk) {
                cityHighestBk = entry.getValue();
                nameOfCityHighBk = entry.getKey();
            }
        }
        System.out.println("\nCity with the highest number of bookings.");
        System.out.println(nameOfCityHighBk + " : " + cityHighestBk);
        
        // 10. Calculate the total pending payment for each room type.
        HashMap<String, Double> totalPendingPayment = new HashMap<>();
        for (Booking bk : bookings) {
            if (bk.paymentStatus.equals("Pending")) {
                totalPendingPayment.put(
                    bk.roomType, 
                    totalPendingPayment.getOrDefault(bk.roomType, 0.0) + bk.nights * bk.pricePerNight
                );
            }
        }

        System.out.println("\nTotal pending payment for each room type.");
        for (Map.Entry<String, Double> entry : totalPendingPayment.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        
        // Part 3 – Filtering and calculations
        
        // 11. Display bookings where the number of nights is greater than 3.
        System.out.println("\nBookings where nights are greater than 3.");
        for (Booking bk : bookings) {
            if (bk.nights > 3) {
                System.out.println(bk);
            }
        }

        // 12. Find the highest individual booking amount and display its customer name.
        double highestIndividualBkAmt = Integer.MIN_VALUE;
        String highestIndividualBkAmtName = "";

        for (Booking bk : bookings) {
            if (bk.nights * bk.pricePerNight > highestIndividualBkAmt) {
                highestIndividualBkAmt = bk.nights * bk.pricePerNight;
                highestIndividualBkAmtName = bk.customerName;
            }
        }
        System.out.println("\nHighest individual booking amount and display its customer name.");
        System.out.println(highestIndividualBkAmtName + " : " + highestIndividualBkAmt);
        
        // 13. Find the lowest individual booking amount and display its customer name.
        double lowestIndividualBkAmt = Integer.MAX_VALUE;
        String lowestIndividualBkAmtName = "";

        for (Booking bk : bookings) {
            if (bk.nights * bk.pricePerNight < lowestIndividualBkAmt) {
                lowestIndividualBkAmt = bk.nights * bk.pricePerNight;
                lowestIndividualBkAmtName = bk.customerName;
            }
        }
        System.out.println("\nLowest individual booking amount and display its customer name.");
        System.out.println(lowestIndividualBkAmtName + " : " + lowestIndividualBkAmt);
        
        // 14. Calculate the average booking amount across all bookings.
        double totalBookingAmount = 0;
        for (Booking bk : bookings) {
            totalBookingAmount += bk.nights * bk.pricePerNight;
        }
        double averageBookingAmount = totalBookingAmount / bookings.size();
        System.out.println("\nAverage booking amount across all bookings : " + averageBookingAmount);
        
        // 15. Count Paid and Pending bookings separately.
        int paidCount = 0;
        int pendingCount = 0;
        for (Booking bk : bookings) {
            if (bk.paymentStatus.equals("Paid")) {
                paidCount++;
            } else if (bk.paymentStatus.equals("Pending")) {
                pendingCount++;
            }
        }

        System.out.println("Paid Count : " + paidCount);
        System.out.println("Pending Count : " + pendingCount);
        
        
        // Part 4 – Advanced Collection Practice
        
        // 16. Find customers who booked rooms in more than one city.
        HashMap<String, HashSet<String>> customerCities = new HashMap<>();

        for (Booking bk : bookings) {
            customerCities.putIfAbsent(
                bk.customerName, new HashSet<>()
            );

            customerCities.get(bk.customerName).add(bk.city);
        }

        System.out.println("\nCustomers who booked rooms in more than one city.");
        for (Map.Entry<String, HashSet<String>> entry : customerCities.entrySet()) {
            if (entry.getValue().size() > 1) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
        
        // 17. Store customer names and their unique booked room types using a nested HashMap and HashSet.
        HashMap<String, HashSet<String>> customerRoomTypes = new HashMap<>();
        for (Booking bk : bookings) {
            customerRoomTypes.putIfAbsent(
                bk.customerName, new HashSet<>()
            );
            
            customerRoomTypes.get(bk.customerName).add(bk.roomType);
        }

        System.out.println("\nCustomer names and their unique booked room types");
        for (Map.Entry<String, HashSet<String>> entry : customerRoomTypes.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 18. Calculate city-wise Paid revenue and Pending amount separately using a nested HashMap.
        HashMap<String, HashMap<String, Double>> cityRevenue = new HashMap<>();
        for (Booking bk : bookings) {
            cityRevenue.putIfAbsent(
                bk.city, new HashMap<>()
            );
            
            cityRevenue.get(bk.city).merge(
                bk.paymentStatus, 
                bk.nights * bk.pricePerNight, 
                Double::sum
            );
        }

        System.out.println("\n=== CITY-WISE PAYMENT SUMMARY ===");
        for (Map.Entry<String, HashMap<String, Double>> entry : cityRevenue.entrySet()) {
            System.out.println("\nCity: " + entry.getKey());

            for (Map.Entry<String, Double> payment : entry.getValue().entrySet()) {
                System.out.println(payment.getKey() + " Amount: ₹" + payment.getValue());
            }
        }
        
        // 19. Sort bookings by number of nights in descending order and display the top 3.
        bookings.sort(new Comparator<Booking>() {
            @Override
            public int compare(Booking b1, Booking b2) {
                return Integer.compare(b2.nights, b1.nights);
            }
        });

        System.out.println("\nBookings by number of nights in descending order and display the top 3.");
        int counts = 0;
        for (Booking bk : bookings) {
            if (counts < 3) {
                System.out.println(bk);
                counts++;
            }
        }
        
        // 20. Find the top 3 room types based on average booking amount.
        HashMap<String, Double> roomTotalAmount = new HashMap<>();
        HashMap<String, Integer> roomBkCount = new HashMap<>();

        for (Booking bk : bookings) {
            roomTotalAmount.put(
                bk.roomType, 
                roomTotalAmount.getOrDefault(bk.roomType, 0.0) + bk.nights * bk.pricePerNight
            );

            roomBkCount.put(
                bk.roomType, 
                roomBkCount.getOrDefault(bk.roomType, 0) + 1
            );
        }

        ArrayList<Map.Entry<String, Double>> roomAvgList = new ArrayList<>();

        for (Map.Entry<String, Double> entry : roomTotalAmount.entrySet()) {
            double avgBkAmt = entry.getValue() / roomBkCount.get(entry.getKey());

            roomAvgList.add(
                new AbstractMap.SimpleEntry<>(entry.getKey(), avgBkAmt)
            );
        }

        roomAvgList.sort(new Comparator<Map.Entry<String, Double>>() {
            @Override
            public int compare(Entry<String, Double> e1, Entry<String, Double> e2) {
                return Double.compare(e2.getValue(), e1.getValue());
            }
        });

        System.out.println("\nTop 3 room types based on average booking amount.");
        int topCount = 0;
        for (Map.Entry<String, Double> entry : roomAvgList) {
            if (topCount < 3) {
                System.out.println((topCount + 1) + ". " + entry.getKey() + " : " + entry.getValue());
                topCount++;
            }
        }
    
    }
}
