// package Event_Ticket_Booking_and_Venue_Revenue_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;

public class Event_Ticket_Booking_Analyzer {
    public static void main(String[] args) {
        ArrayList<Ticket> tickets = new ArrayList<>();

        tickets.add(new Ticket(101, "Rahul", "Music Concert", "Pune", "VIP", 2, 3000));
        tickets.add(new Ticket(102, "Priya", "Tech Conference", "Mumbai", "Regular", 3, 1500));
        tickets.add(new Ticket(103, "Amit", "Cricket Match", "Delhi", "Premium", 2, 2500));
        tickets.add(new Ticket(104, "Sneha", "Music Concert", "Pune", "Regular", 4, 1200));
        tickets.add(new Ticket(105, "Karan", "Tech Conference", "Mumbai", "VIP", 1, 4000));
        tickets.add(new Ticket(106, "Neha", "Cricket Match", "Delhi", "Regular", 5, 1000));
        tickets.add(new Ticket(107, "Rohit", "Music Concert", "Nashik", "Premium", 3, 2500));
        tickets.add(new Ticket(108, "Pooja", "Tech Conference", "Pune", "Regular", 2, 1500));
        tickets.add(new Ticket(109, "Sagar", "Cricket Match", "Mumbai", "VIP", 2, 3500));
        tickets.add(new Ticket(110, "Meera", "Music Concert", "Delhi", "Premium", 1, 2500));
        tickets.add(new Ticket(111, "Vishal", "Tech Conference", "Nashik", "VIP", 2, 4000));
        tickets.add(new Ticket(112, "Anjali", "Cricket Match", "Pune", "Regular", 3, 1000));

        
        // 1. Display all ticket booking details.
        System.out.println("\nDisplay all ticket booking details.");
        for (Ticket tkt : tickets) {
            System.out.println(tkt);
        }
        
        // 2. Store customer name and total booking amount in a HashMap.
        HashMap<String, Double> nameBookAmount = new HashMap<>();
        for (Ticket tkt : tickets) {
            nameBookAmount.put(
                tkt.customerName, 
                nameBookAmount.getOrDefault(tkt.customerName, 0.0) + tkt.ticketsBooked * tkt.pricePerTicket
            );
        }

        System.out.println("\nCustomer name and total booking amount");
        for (Map.Entry<String, Double> entry : nameBookAmount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 3. Display bookings where total amount is greater than ₹5,000.
        System.out.println("\nDisplay bookings where total amount is greater than ₹5,000.");
        for (Ticket tkt : tickets) {
            if (tkt.ticketsBooked * tkt.pricePerTicket > 5000) {
                System.out.println(tkt);
            }
        }

        // for (Map.Entry<String, Double> entry : nameBookAmount.entrySet()) {
        //     if (entry.getValue() > 5000) {
        //         System.out.println(entry.getKey() + " : " + entry.getValue());
        //     }
        // }
        
        // 4. Calculate total event revenue.
        double totalEventRevenue = 0;
        for (Ticket tkt : tickets) {
            totalEventRevenue += tkt.ticketsBooked * tkt.pricePerTicket;
        }
        System.out.println("\nTotal event revenue is : " + totalEventRevenue);
        
        // 5. Find the customer with the highest booking amount.
        double highestBookAmt = Double.MIN_VALUE;
        String nameOfHighestBook = "";

        for (Map.Entry<String, Double> entry : nameBookAmount.entrySet()) { 
            if (entry.getValue() > highestBookAmt) {
                highestBookAmt = entry.getValue();
                nameOfHighestBook = entry.getKey();
            }
        }
        System.out.println("\nCustomer with the highest booking amount.");
        System.out.println(nameOfHighestBook + " : " + highestBookAmt);
        
        // 6. Calculate total revenue for each event.
        HashMap<String, Double> revenueEvent = new HashMap<>();
        for (Ticket tkt : tickets) {
            revenueEvent.put(
                tkt.eventName, 
                revenueEvent.getOrDefault(tkt.eventName, 0.0) + tkt.ticketsBooked * tkt.pricePerTicket
            );
        }

        System.out.println("\nTotal revenue for each event.");
        for (Map.Entry<String, Double> entry : revenueEvent.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 7. Count bookings for each ticket type.
        HashMap<String, Integer> countTicketType = new HashMap<>();
        for (Ticket tkt : tickets) {
            countTicketType.put(
                tkt.ticketType, 
                countTicketType.getOrDefault(tkt.ticketType, 0) + 1
            );
        }

        System.out.println("\nCount bookings for each ticket type.");
        for (Map.Entry<String, Integer> entry : countTicketType.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 8. Calculate total tickets booked for each venue.
        HashMap<String, Integer> ticketCount = new HashMap<>();
        for (Ticket tkt : tickets) {
            ticketCount.put(
                tkt.venue, 
                ticketCount.getOrDefault(tkt.venue, 0) + tkt.ticketsBooked
            );
        }

        System.out.println("\nTotal tickets booked for each venue.");
        for (Map.Entry<String, Integer> entry : ticketCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 9. Find the venue with the highest ticket revenue.
        HashMap<String, Double> venueRevenue = new HashMap<>();
        for (Ticket tkt : tickets) {
            venueRevenue.put(
                tkt.venue, 
                venueRevenue.getOrDefault(tkt.venue, 0.0) + tkt.ticketsBooked * tkt.pricePerTicket
            );
        }

        double highest_ticket_revenue = Double.MIN_VALUE;
        String venueName = "";
        for (Map.Entry<String, Double> entry : venueRevenue.entrySet()) {
            if (entry.getValue() > highest_ticket_revenue) {
                highest_ticket_revenue = entry.getValue();
                venueName = entry.getKey();
            }
        }
        System.out.println("\nvVenue with the highest ticket revenue.");
        System.out.println(venueName + " : " + highest_ticket_revenue);
        
        // 10. Store all unique event names using HashSet and display their count.
        HashSet<String> uniqueEventName = new HashSet<>();
        for (Ticket tkt : tickets) {
            uniqueEventName.add(tkt.eventName);
        }
        System.out.println("\nUnique Event Names : " + uniqueEventName);
        System.out.println("Unique Event Count : " + uniqueEventName.size());
        
        // 11. Calculate average ticket price for each event using nested HashMap.
        HashMap<String, HashMap<String, Double>> eventDetails = new HashMap<>();
        for (Ticket tkt : tickets) {
            eventDetails.putIfAbsent(tkt.eventName, new HashMap<>());

            HashMap<String, Double> details = eventDetails.get(tkt.eventName);

            details.put(
                "revenue", 
                details.getOrDefault("revenue", 0.0)
                    + tkt.ticketsBooked * tkt.pricePerTicket
            );

            details.put(
                "tickets", 
                details.getOrDefault("tickets", 0.0) 
                    + tkt.ticketsBooked
            );
        }

        System.out.println("\nAverage ticket price for each event");
        for (Map.Entry<String, HashMap<String, Double>> entry : eventDetails.entrySet()) {
            HashMap<String, Double> details = entry.getValue();

            System.out.println("Event : " + entry.getKey());
            System.out.println("Revenue : " + details.get("revenue"));
            System.out.println("Tickets : " + details.get("tickets"));

            double avgTicketPrice = details.get("revenue") / details.get("tickets");

            System.out.println("Average : " + avgTicketPrice);
            System.out.println("----------------------");
        }

        // HashMap<String, Double> ticketPrice = new HashMap<>();
        // HashMap<String, Integer> avgticketCount = new HashMap<>();

        // for (Ticket tkt : tickets) {
        //     ticketPrice.put(
        //         tkt.eventName, 
        //         ticketPrice.getOrDefault(tkt.eventName, 0.0) + tkt.ticketsBooked * tkt.pricePerTicket
        //     );
            
        //     avgticketCount.put(
        //         tkt.eventName, 
        //         avgticketCount.getOrDefault(tkt.eventName, 0) + tkt.ticketsBooked
        //     );
        // }

        // System.out.println("\nAverage ticket price for each event");
        // for (Map.Entry<String, Double> entry : ticketPrice.entrySet()) {
        //     double avgTicketPrice = (double) entry.getValue() / avgticketCount.get(entry.getKey());
        //     System.out.println(entry.getKey() + " : " + avgTicketPrice);
        // }
        
        
        // 12. Find the event with the highest average ticket price.
        double highest_average_ticket_price = Double.NEGATIVE_INFINITY;
        String high_avg_name = "";
        for (Map.Entry<String, HashMap<String, Double>> entry : eventDetails.entrySet()) {
            HashMap<String, Double> details = entry.getValue();

            double avghigh = details.get("revenue") / details.get("tickets");

            if (avghigh > highest_average_ticket_price) {
                highest_average_ticket_price = avghigh;
                high_avg_name = entry.getKey();
            }
        }
        System.out.println("\nEvent with the highest average ticket price.");
        System.out.println(high_avg_name + " : " + highest_average_ticket_price);
        
        // 13. Sort bookings by total booking amount in descending order and display the top 3.
        ArrayList<Map.Entry<String, Double>> bookings = new ArrayList<>(nameBookAmount.entrySet());

        bookings.sort(new Comparator<Map.Entry<String, Double>>() {
            @Override
            public int compare(Entry<String, Double> e1, Entry<String, Double> e2) {
                return Double.compare(e2.getValue(), e1.getValue());
            }
        });

        System.out.println("\nSorted bookings by total booking amount in descending order and display the top 3.");
        for (int i = 0; i < 3 && i < bookings.size(); i++) {
            System.out.println(bookings.get(i).getKey() + " : " + bookings.get(i).getValue());
        }
        
        // 14. Find the customer who booked the maximum number of tickets.
        HashMap<String, Integer> custoemrBookMaxTicket = new HashMap<>();
        for (Ticket tkt : tickets) {
            custoemrBookMaxTicket.put(
                tkt.customerName, 
                custoemrBookMaxTicket.getOrDefault(tkt.customerName, 0) + tkt.ticketsBooked
            );
        }

        System.out.println("\nCustomer who booked the maximum number of tickets.");
        int maximumNumberOfTickets = Integer.MIN_VALUE;
        String custoemrNameMaxTicket = "";
        for (Map.Entry<String, Integer> entry : custoemrBookMaxTicket.entrySet()) {
            if (entry.getValue() > maximumNumberOfTickets) {
                maximumNumberOfTickets = entry.getValue();
                custoemrNameMaxTicket = entry.getKey();
            }
        }
        System.out.println(custoemrNameMaxTicket + " : " + maximumNumberOfTickets);
        
        // 15. Find the top 3 customers based on total booking amount.
        System.out.println("\nTop 3 customers based on total booking amount.");
        ArrayList<Map.Entry<String, Double>> totalBkAmt = 
                new ArrayList<>(nameBookAmount.entrySet());
       
        totalBkAmt.sort((t1, t2) -> Double.compare(t2.getValue(), t1.getValue()));

        int count = 0;
        for (Map.Entry<String, Double> entry : totalBkAmt) {
            if (count < 3) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
                count++;
            }
        }
        // tickets.sort(new Comparator<Ticket>() {
        //     @Override
        //     public int compare(Ticket t1, Ticket t2) {
        //         return Double.compare(t1.ticketsBooked * t1.pricePerTicket, t2.ticketsBooked * t2.pricePerTicket);
        //     }
        // });

        // System.out.println("\nTop 3 customers based on total booking amount.");
        // int count = 0;
        // for (Ticket tkt :tickets) {
        //     if (count < 3) {
        //         System.out.println(tkt); 
        //         count++;
        //     }
        // }
    
    
    
    }
}
