// package Delivery_and_Shipment_Management_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;

public class Delivery_and_Shipment_Management_Analyzer {
    public static void main(String[] args) {
        ArrayList<Shipment> shipments = new ArrayList<>();

        shipments.add(new Shipment(101, "Rahul", "Pune", "Amit", "Delivered", 150, 2));
        shipments.add(new Shipment(102, "Priya", "Mumbai", "Sneha", "Pending", 200, 4));
        shipments.add(new Shipment(103, "Amit", "Delhi", "Amit", "Delivered", 180, 3));
        shipments.add(new Shipment(104, "Sneha", "Pune", "Rohit", "Delivered", 120, 1));
        shipments.add(new Shipment(105, "Karan", "Mumbai", "Sneha", "Cancelled", 100, 0));
        shipments.add(new Shipment(106, "Neha", "Delhi", "Amit", "Delivered", 250, 2));
        shipments.add(new Shipment(107, "Rohit", "Nashik", "Rohit", "Pending", 160, 5));
        shipments.add(new Shipment(108, "Pooja", "Pune", "Sneha", "Delivered", 140, 3));
        shipments.add(new Shipment(109, "Sagar", "Nashik", "Amit", "Delivered", 190, 2));
        shipments.add(new Shipment(110, "Meera", "Mumbai", "Rohit", "Pending", 220, 4));
        shipments.add(new Shipment(111, "Vishal", "Delhi", "Sneha", "Delivered", 170, 1));
        shipments.add(new Shipment(112, "Anjali", "Pune", "Amit", "Cancelled", 130, 0));

        // 1. Display all shipment details.
        System.out.println("\nDisplay all shipment details.");
        for (Shipment sp : shipments) {
            System.out.println(sp);
        }

        // 2. Store customer name and delivery charge in a HashMap.
        HashMap<String, Double> nameDelvCharge = new HashMap<>();
        for (Shipment sp : shipments) {
            nameDelvCharge.put(
                    sp.customerName,
                    nameDelvCharge.getOrDefault(sp.customerName, 0.0) + sp.deliveryCharge);
        }

        System.out.println("\nCustomer name and delivery charge");
        for (Map.Entry<String, Double> entry : nameDelvCharge.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // 3. Display shipments having delivery charge greater than ₹150.
        System.out.println("\nDisplay shipments having delivery charge greater than ₹150.");
        for (Shipment sp : shipments) {
            if (sp.deliveryCharge > 150) {
                System.out.println(sp);
            }
        }

        // 4. Calculate total delivery charges.
        int totalDeliveryCharges = 0;
        for (Shipment sp : shipments) {
            totalDeliveryCharges += sp.deliveryCharge;
        }
        System.out.println("\nTotal delivery charges : " + totalDeliveryCharges);

        // 5. Find the customer who paid the highest delivery charge.
        double highestDelvCharge = Double.MIN_VALUE;
        String highDelvName = "";
        for (Map.Entry<String, Double> entry : nameDelvCharge.entrySet()) {
            if (entry.getValue() > highestDelvCharge) {
                highestDelvCharge = entry.getValue();
                highDelvName = entry.getKey();
            }
        }
        System.out.println("\nCustomer who paid the highest delivery charge.");
        System.out.println(highDelvName + " : " + highestDelvCharge);

        // 6. Calculate total delivery charges for each city.
        HashMap<String, Double> delvChargeCity = new HashMap<>();
        for (Shipment sp : shipments) {
            delvChargeCity.put(
                    sp.city,
                    delvChargeCity.getOrDefault(sp.city, 0.0) + sp.deliveryCharge);
        }

        System.out.println("\nTotal delivery charges for each city.");
        for (Map.Entry<String, Double> entry : delvChargeCity.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // 7. Count shipments for each delivery status.
        HashMap<String, Integer> shipDelvStatus = new HashMap<>();
        for (Shipment sp : shipments) {
            shipDelvStatus.put(
                    sp.status,
                    shipDelvStatus.getOrDefault(sp.status, 0) + 1);
        }

        System.out.println("\nCount shipments for each delivery status.");
        for (Map.Entry<String, Integer> entry : shipDelvStatus.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // 8. Calculate total delivery charges handled by each delivery agent.
        HashMap<String, Double> totalDelvChargeAgent = new HashMap<>();
        for (Shipment sp : shipments) {
            totalDelvChargeAgent.put(
                    sp.deliveryAgent,
                    totalDelvChargeAgent.getOrDefault(sp.deliveryAgent, 0.0) + sp.deliveryCharge);
        }

        System.out.println("\nTotal delivery charges handled by each delivery agent.");
        for (Map.Entry<String, Double> entry : totalDelvChargeAgent.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // 9. Find the delivery agent who handled the maximum number of shipments.
        HashMap<String, Integer> agentShipCount = new HashMap<>();
        for (Shipment sp : shipments) {
            agentShipCount.put(
                    sp.deliveryAgent,
                    agentShipCount.getOrDefault(sp.deliveryAgent, 0) + 1);
        }

        System.out.println("\nDelivery agent who handled the maximum number of shipments.");
        int maximumNumOfShip = Integer.MIN_VALUE;
        String maxName = "";
        for (Map.Entry<String, Integer> entry : agentShipCount.entrySet()) {
            if (entry.getValue() > maximumNumOfShip) {
                maximumNumOfShip = entry.getValue();
                maxName = entry.getKey();
            }
        }
        System.out.println(maxName + " : " + maximumNumOfShip);

        // 10. Store all unique cities using HashSet and display their count.
        HashSet<String> uniqueCity = new HashSet<>();
        for (Shipment sp : shipments) {
            uniqueCity.add(sp.city);
        }
        System.out.println("\nUnique Cities Names : " + uniqueCity);
        System.out.println("Unique Cities Count : " + uniqueCity.size());

        // 11. Calculate average delivery days for each city using nested HashMap.
        HashMap<String, Integer> cityTotalDays = new HashMap<>();
        HashMap<String, Integer> cityShipCount = new HashMap<>();
        for (Shipment sp : shipments) {
            cityTotalDays.put(
                    sp.city,
                    cityTotalDays.getOrDefault(sp.city, 0) + sp.deliveryDays);

            cityShipCount.put(
                    sp.city,
                    cityShipCount.getOrDefault(sp.city, 0) + 1);
        }

        System.out.println("\nAverage delivery days for each city");
        for (Map.Entry<String, Integer> entry : cityTotalDays.entrySet()) {
            double avgDelvDay = (double) entry.getValue() / cityShipCount.get(entry.getKey());

            System.out.println(
                    "City : " + entry.getKey() +
                            ", Average Delivery Days : " + avgDelvDay);
        }

        // 12. Find the city with the highest average delivery days.
        double cityHighestAVgDay = Double.MIN_VALUE;
        String cityName = "";

        for (Map.Entry<String, Integer> entry : cityTotalDays.entrySet()) {
            double avg = (double) entry.getValue() / cityShipCount.get(entry.getKey());

            if (avg > cityHighestAVgDay) {
                cityHighestAVgDay = avg;
                cityName = entry.getKey();
            }
        }
        System.out.println("\nCity with the highest average delivery days.");
        System.out.println(cityName + " : " + cityHighestAVgDay);

        // 13. Sort shipments by delivery charge in descending order and display the top
        // 3.
        shipments.sort(new Comparator<Shipment>() {
            @Override
            public int compare(Shipment s1, Shipment s2) {
                return Double.compare(s2.deliveryCharge, s1.deliveryCharge);
            }
        });

        System.out.println("\nSorted Shipments by delivery charge in descending order and display the top 3.");
        int count = 0;
        for (Shipment sp : shipments) {
            if (count < 3) {
                System.out.println(sp);
                count++;
            }
        }

        // 14. Find the delivery agent with the highest total delivery charges.
        double highestTotalDelvCharges = Double.MIN_VALUE;
        String agentName = "";
        for (Map.Entry<String, Double> entry : totalDelvChargeAgent.entrySet()) {
            if (entry.getValue() > highestTotalDelvCharges) {
                highestTotalDelvCharges = entry.getValue();
                agentName = entry.getKey();
            }
        }
        System.out.println("\nDelivery agent with the highest total delivery charges.");
        System.out.println(agentName + " : " + highestTotalDelvCharges);

        // 15. Find the top 3 delivery agents based on total delivery charges.
        ArrayList<Map.Entry<String, Double>> agentList = new ArrayList<>(totalDelvChargeAgent.entrySet());

        agentList.sort(new Comparator<Map.Entry<String, Double>>() {
            @Override
            public int compare(Entry<String, Double> e1, Entry<String, Double> e2) {
                return Double.compare(e2.getValue(), e1.getValue());
            }
        });

        System.out.println("\nTop 3 delivery agents based on total delivery charges.");

        for (int i = 0; i < 3 && i < agentList.size(); i++) {
            System.out.println(agentList.get(i).getKey() + " : " + agentList.get(i).getValue());
        }

    }
}
