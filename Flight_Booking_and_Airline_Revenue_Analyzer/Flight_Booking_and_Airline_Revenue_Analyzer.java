// package Flight_Booking_and_Airline_Revenue_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;

public class Flight_Booking_and_Airline_Revenue_Analyzer {
    public static void main(String[] args) {
        ArrayList<Flight> flights = new ArrayList<>();

        flights.add(new Flight(101, "Rahul", "IndiGo", "Pune", "Delhi", "Economy", 2, 4500));
        flights.add(new Flight(102, "Priya", "Air India", "Mumbai", "Bangalore", "Business", 1, 12000));
        flights.add(new Flight(103, "Amit", "Vistara", "Delhi", "Mumbai", "Economy", 3, 5500));
        flights.add(new Flight(104, "Sneha", "IndiGo", "Pune", "Goa", "Premium", 2, 7000));
        flights.add(new Flight(105, "Karan", "Air India", "Mumbai", "Delhi", "Economy", 4, 5000));
        flights.add(new Flight(106, "Neha", "Vistara", "Delhi", "Pune", "Business", 2, 15000));
        flights.add(new Flight(107, "Rohit", "IndiGo", "Nashik", "Mumbai", "Economy", 3, 3500));
        flights.add(new Flight(108, "Pooja", "Air India", "Pune", "Bangalore", "Premium", 1, 9000));
        flights.add(new Flight(109, "Sagar", "Vistara", "Mumbai", "Goa", "Business", 2, 11000));
        flights.add(new Flight(110, "Meera", "IndiGo", "Delhi", "Pune", "Economy", 2, 6000));
        flights.add(new Flight(111, "Vishal", "Air India", "Nashik", "Delhi", "Business", 1, 13000));
        flights.add(new Flight(112, "Anjali", "Vistara", "Pune", "Mumbai", "Premium", 3, 8000));

        
        // 1. Display all flight booking details.
        System.out.println("\nDisplay all flight booking details.");
        for (Flight fly : flights) {
            System.out.println(fly);
        }
        
        // 2. Store passenger name and total booking amount in a HashMap.
        HashMap<String, Double> nameBookAmt = new HashMap<>();
        for (Flight fly : flights) {
            nameBookAmt.put(
                fly.passengerName, 
                nameBookAmt.getOrDefault(fly.passengerName, 0.0) + fly.passengers * fly.ticketPrice
            );
        }

        System.out.println("\nPassenger name and total booking amount");
        for (Map.Entry<String, Double> entry : nameBookAmt.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 3. Display bookings where total booking amount is greater than ₹15,000.
        System.out.println("\nDisplay bookings where total booking amount is greater than ₹15,000.");
        for (Flight fly : flights) {
            if (fly.passengers * fly.ticketPrice > 15000) {
                System.out.println(fly);
            }
        }
        
        // 4. Calculate total airline revenue.
        double totalAirlineRevenue = 0;
        for (Flight fly : flights) {
            totalAirlineRevenue += fly.passengers * fly.ticketPrice;
        }
        System.out.println("\nTotal airline revenue : " + totalAirlineRevenue);
        
        // 5. Find the passenger with the highest booking amount.
        double passengeHighBookAmt = Double.MIN_VALUE;
        String passengerNameHigh = "";
        for (Map.Entry<String, Double> entry : nameBookAmt.entrySet()) {
            if (entry.getValue() > passengeHighBookAmt) {
                passengeHighBookAmt = entry.getValue();
                passengerNameHigh = entry.getKey();
            }
        }
        System.out.println("\nPassenger with the highest booking amount.");
        System.out.println(passengerNameHigh + " : " + passengeHighBookAmt);
        
        // 6. Calculate total revenue for each airline.
        HashMap<String, Double> totalAirlineRev = new HashMap<>();
        for (Flight fly : flights) {
            totalAirlineRev.put(
                fly.airline, 
                totalAirlineRev.getOrDefault(fly.airline, 0.0) + fly.passengers * fly.ticketPrice
            );
        }

        System.out.println("\nTotal revenue for each airline.");
        for (Map.Entry<String, Double> entry : totalAirlineRev.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 7. Count bookings for each seat class.
        HashMap<String, Integer> bookSeatClass = new HashMap<>();
        for (Flight fly : flights) {
            bookSeatClass.put(
                fly.seatClass, 
                bookSeatClass.getOrDefault(fly.seatClass, 0) + 1
            );
        }

        System.out.println("\n777..  Count bookings for each seat class.");
        for (Map.Entry<String, Integer> entry : bookSeatClass.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 8. Calculate total passengers for each destination.
        HashMap<String, Integer> passengerDest = new HashMap<>();
        for (Flight fly : flights) {
            passengerDest.put(
                fly.destination, 
                passengerDest.getOrDefault(fly.destination, 0) + fly.passengers
            );
        }

        System.err.println("\nTotal passengers for each destination.");
        for (Map.Entry<String, Integer> entry : passengerDest.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 9. Find the airline with the highest total revenue.
        double airlineHighRevenue = Double.MIN_VALUE;
        String airlineName = "";

        for (Map.Entry<String, Double> entry : totalAirlineRev.entrySet()) {
            if (entry.getValue() > airlineHighRevenue) {
                airlineHighRevenue = entry.getValue();
                airlineName = entry.getKey();
            }
        }
        System.out.println("\nAirline with the highest total revenue.");
        System.out.println(airlineName + " : " + airlineHighRevenue);
        
        // 10. Store all unique destinations using HashSet and display their count.
        HashSet<String> uniqueDest = new HashSet<>();
        for (Flight fly : flights) {
            uniqueDest.add(fly.destination);
        }
        System.out.println("\nUnique destinations are : " + uniqueDest);
        System.out.println("Destinations Count is  : " + uniqueDest.size());
        
        // 11. Calculate average ticket price for each airline using nested HashMap.
        HashMap<String, HashMap<String, Double>> airlineDetails = new HashMap<>();

        for (Flight fly : flights) {
            airlineDetails.putIfAbsent(fly.airline, new HashMap<>());

            HashMap<String, Double> details = airlineDetails.get(fly.airline);

            details.put(
                "revenue", 
                details.getOrDefault("revenue", 0.0) + fly.passengers * fly.ticketPrice
            );

            details.put(
                "passenger", 
                details.getOrDefault("passenger", 0.0) + fly.passengers
            );
        }

        System.out.println("\nAverage ticket price for each airline");

        for (Map.Entry<String, HashMap<String, Double>> entry : airlineDetails.entrySet()) {
            HashMap<String, Double> details = entry.getValue();

            double revenue = details.get("revenue");
            double passenger = details.get("passenger");

            double average = revenue / passenger;

            System.out.println(entry.getKey() + " : " + average);
        }

        // HashMap<String, Double> ticketPrice = new HashMap<>();
        // HashMap<String, Integer> ticketCount = new HashMap<>();

        // for (Flight fly : flights) {
        //     ticketPrice.put(
        //         fly.airline, 
        //         ticketPrice.getOrDefault(fly.airline, 0.0) + fly.passengers * fly.ticketPrice
        //     );

        //     ticketCount.put(
        //         fly.airline, 
        //         ticketCount.getOrDefault(fly.airline, 0) + fly.passengers
        //     );
        // }

        // System.out.println("\nAverage ticket price for each airline");
        // for (Map.Entry<String, Double> entry : ticketPrice.entrySet()) {
        //     double avgTicketPrice = (double) entry.getValue() / ticketCount.get(entry.getKey());
        //     System.out.println(entry.getKey() + " : " + avgTicketPrice);
        // }
        
        // 12. Find the airline with the highest average ticket price.
        double highestAverageTicketPrice = Double.MIN_VALUE;
        String highestAverageTicketPriceName = "";

        for (Map.Entry<String, HashMap<String, Double>> entry : airlineDetails.entrySet()) {
            
            HashMap<String, Double> details = entry.getValue();

            double revenue = details.get("revenue");
            double passenger = details.get("passenger");

            double avgTicketPrice = revenue / passenger;
            if (avgTicketPrice > highestAverageTicketPrice) {
                highestAverageTicketPrice = avgTicketPrice;
                highestAverageTicketPriceName = entry.getKey();
            }
        }
        System.out.println("\nAirline with the highest average ticket price.");
        System.out.println(highestAverageTicketPriceName + " : " + highestAverageTicketPrice);
        
        // 13. Sort flight bookings by total booking amount in descending order and display the top 3.
        flights.sort(new Comparator<Flight>() {
            @Override
            public int compare(Flight f1, Flight f2) {
                return Double.compare(f2.passengers * f2.ticketPrice, f1.passengers * f1.ticketPrice);
            }
        });

        System.out.println("\nSorted flight bookings by total booking amount in descending order and display the top 3.");
        int count = 0;
        for (Flight fly : flights) {
            if (count < 3) {
                System.out.println(fly);
                count++;
            }
        }
        
        // 14. Find the destination with the maximum number of passengers.
        int destMaxNumPassenger = Integer.MIN_VALUE;
        String destinationName = "";
        for (Map.Entry<String, Integer> entry : passengerDest.entrySet()) {
            if (entry.getValue() > destMaxNumPassenger) {
                destMaxNumPassenger = entry.getValue();
                destinationName = entry.getKey();
            }
        }
        System.out.println("\nDestination with the maximum number of passengers.");
        System.out.println(destinationName + " : " + destMaxNumPassenger);
        
        // 15. Find the top 3 passengers based on total booking amount.
        ArrayList<Map.Entry<String, Double>> passenger = 
                new ArrayList<>(nameBookAmt.entrySet());

        passenger.sort(new Comparator<Map.Entry<String, Double>>() {
            @Override
            public int compare(Entry<String, Double> e1, Entry<String, Double> e2) {
                return Double.compare(e2.getValue(), e1.getValue());
            }
        });

        System.out.println("\nTop 3 passengers based on total booking amount.");
        for (int i = 0; i < 3 && i < passenger.size(); i++) {
            System.out.println(passenger.get(i).getKey() + " : " + passenger.get(i).getValue());
        }

    }
}
