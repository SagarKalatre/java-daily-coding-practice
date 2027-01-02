// package Car_Rental_and_Fleet_Utilization_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;

public class Car_Rental_and_Fleet_Utilization_Analyzer {
    public static void main(String[] args) {
        ArrayList<Rental> rentals = new ArrayList<>();

        rentals.add(new Rental(101, "Rahul", "SUV", "Pune", "Completed", 3, 2500, 500));
        rentals.add(new Rental(102, "Priya", "Sedan", "Mumbai", "Completed", 2, 1800, 300));
        rentals.add(new Rental(103, "Amit", "Hatchback", "Pune", "Pending", 4, 1200, 400));
        rentals.add(new Rental(104, "Sneha", "SUV", "Delhi", "Completed", 5, 2500, 700));
        rentals.add(new Rental(105, "Karan", "Sedan", "Mumbai", "Cancelled", 2, 1800, 0));
        rentals.add(new Rental(106, "Neha", "Luxury", "Pune", "Completed", 3, 5000, 1000));
        rentals.add(new Rental(107, "Rohit", "Hatchback", "Nashik", "Completed", 2, 1200, 250));
        rentals.add(new Rental(108, "Pooja", "SUV", "Mumbai", "Pending", 4, 2500, 600));
        rentals.add(new Rental(109, "Sagar", "Luxury", "Delhi", "Completed", 2, 5000, 800));
        rentals.add(new Rental(110, "Meera", "Sedan", "Pune", "Completed", 3, 1800, 350));
        rentals.add(new Rental(111, "Vishal", "Hatchback", "Nashik", "Pending", 5, 1200, 500));
        rentals.add(new Rental(112, "Anjali", "Luxury", "Mumbai", "Completed", 4, 5000, 1200));


        // 1. Display all rental records.
        System.out.println("\nDisplay all rental records.");
        for (Rental car : rentals) {
            System.out.println(car);
        }
        
        // 2. Store customer names and their total rental amounts in a HashMap.
        HashMap<String, Double> nameRentalAmt = new HashMap<>();
        for (Rental car : rentals) {
            nameRentalAmt.put(
                car.customerName, 
                nameRentalAmt.getOrDefault(car.customerName, 0.0) + (car.rentalDays * car.dailyRate) + car.fuelCharge
            );
        }

        System.out.println("\nCustomer names and their total rental amounts");
        for (Map.Entry<String, Double> entry : nameRentalAmt.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 3. Display rentals whose total amount is greater than ₹10,000.
        System.out.println("\nDisplay rentals whose total amount is greater than ₹10,000.");
        for (Rental car : rentals) {
            if ((car.rentalDays * car.dailyRate) + car.fuelCharge > 10000) {
                System.out.println(car);
            }
        }
        
        // 4. Calculate total rental revenue.  
        double totalRentalRev = 0;         
        for (Rental car : rentals) {
            totalRentalRev += (car.rentalDays * car.dailyRate) + car.fuelCharge;
        }
        System.out.println("\nTotal rental revenue is : " + totalRentalRev);
        
        // 5. Find the customer with the highest total rental amount.
        double highestTotalRetalRev = Double.MIN_VALUE;
        String highestRentalCustName = "";
        for (Map.Entry<String, Double> entry : nameRentalAmt.entrySet()) {
            if (entry.getValue() > highestTotalRetalRev) {
                highestTotalRetalRev = entry.getValue();
                highestRentalCustName = entry.getKey();
            }
        }
        System.out.println("\nCustomer with the highest total rental amount.");
        System.out.println(highestRentalCustName + " : " + highestTotalRetalRev);
        
        // 6. Calculate total revenue for each vehicle type.
        HashMap<String, Double> totalRevVehicle = new HashMap<>();
        for (Rental car : rentals) {
            totalRevVehicle.put(
                car.vehicleType, 
                totalRevVehicle.getOrDefault(car.vehicleType, 0.0) + (car.rentalDays * car.dailyRate) + car.fuelCharge
            );
        }

        System.out.println("\nTotal revenue for each vehicle type.");
        for (Map.Entry<String, Double> entry : totalRevVehicle.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 7. Count rentals for each rental status.
        HashMap<String, Integer> rentalSta = new HashMap<>();
        for (Rental car : rentals) {
            rentalSta.put(
                car.rentalStatus, 
                rentalSta.getOrDefault(car.rentalStatus, 0) + 1
            );
        }

        System.out.println("\nCount rentals for each rental status.");
        for (Map.Entry<String, Integer> entry : rentalSta.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 8. Calculate total rental days for each branch.
        HashMap<String, Integer> totalRetDayBranch = new HashMap<>();
        for (Rental car : rentals) {
            totalRetDayBranch.put(
                car.branch, 
                totalRetDayBranch.getOrDefault(car.branch, 0) + car.rentalDays
            );
        }

        System.out.println("\nTotal rental days for each branch.");        
        for (Map.Entry<String, Integer> entry : totalRetDayBranch.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 9. Find the branch with the highest rental revenue.
        HashMap<String, Double> branchRevenue = new HashMap<>();
        for (Rental car : rentals) {
            double revenue = (car.rentalDays * car.dailyRate) + car.fuelCharge;
            branchRevenue.put(
                car.branch, 
                branchRevenue.getOrDefault(car.branch, 0.0) + revenue
            );
        }

        System.out.println("\nBranch with the highest rental revenue.");
        double highestRentalRev = Double.MIN_VALUE;
        String highestCityRentalName = "";
        for (Map.Entry<String, Double> entry : branchRevenue.entrySet()) {
            if (entry.getValue() > highestRentalRev) {
                highestRentalRev = entry.getValue();
                highestCityRentalName = entry.getKey();
            }
        }
        System.out.println(highestCityRentalName + " : " + highestRentalRev);
        
        // 10. Find all unique vehicle types using HashSet.
        HashSet<String> uniqueVehicleType = new HashSet<>();
        for (Rental car : rentals) {
            uniqueVehicleType.add(car.vehicleType);
        }
        System.out.println("\nUnique Vehicle Types : " + uniqueVehicleType);
        System.out.println("Unique Vehicle Count : " + uniqueVehicleType.size());
        
        // 11. Calculate the average rental days for each vehicle type using a nested HashMap.
        HashMap<String, HashMap<String, Double>> vechicleDetails = new HashMap<>();
        for (Rental car : rentals) {
            vechicleDetails.putIfAbsent(car.vehicleType, new HashMap<>());

            HashMap<String, Double> details = vechicleDetails.get(car.vehicleType);

            details.put(
                "totalDays", 
                details.getOrDefault("totalDays", 0.0) + car.rentalDays
            );

            details.put(
                "count", 
                details.getOrDefault("count", 0.0) + 1
            );
        }

        System.out.println("\nAverage rental days for each vehicle type");
        for (Map.Entry<String, HashMap<String, Double>> entry : vechicleDetails.entrySet()) {
            HashMap<String, Double> details = entry.getValue();

            double totalDays = details.get("totalDays");
            double count = details.get("count");

            double average = totalDays / count;

            System.out.println(entry.getKey() + " : " + average);
        }
        
        // 12. Find the vehicle type with the highest average rental days.

        double highestAvgRentDays = Double.MIN_VALUE;
        String vechicleName = "";
        for (Map.Entry<String, HashMap<String, Double>> entry : vechicleDetails.entrySet()) {
            HashMap<String, Double> details = entry.getValue();

            double totalDays = details.get("totalDays");
            double count = details.get("count");

            double average = totalDays / count;

            if (average > highestAvgRentDays) {
                highestAvgRentDays = average;
                vechicleName = entry.getKey();
            }
        }
        System.out.println("\nVehicle type with the highest average rental days.");
        System.out.println(vechicleName + " : " + highestAvgRentDays);
        
        // 13. Sort rental records by total rental amount in descending order and display the top 3.
        ArrayList<Rental> sortedRentals = new ArrayList<>(rentals);

        sortedRentals.sort(new Comparator<Rental>() {
            @Override
            public int compare(Rental r1, Rental r2) {
                double amount1 = (r1.rentalDays * r1.dailyRate) + r1.fuelCharge;
                double amount2 = (r2.rentalDays * r2.dailyRate) + r2.fuelCharge;
                return Double.compare(amount2, amount1);
            }
        });

        System.out.println("\nSorted rental records by total rental amount in descending order and display the top 3.");
        for (int i = 0; i < 3; i++) {
            System.out.println(sortedRentals.get(i));
        }
        
        // 14. Find the customer who rented vehicles for the highest total number of days.
        HashMap<String, Integer> rentedVehicleDays = new HashMap<>();
        for (Rental car : rentals) {
            rentedVehicleDays.put(
                car.customerName, 
                rentedVehicleDays.getOrDefault(car.customerName, 0) + car.rentalDays
            );
        }

        System.out.println("\nCustomer who rented vehicles for the highest total number of days.");
        int highestTotalNumDay = Integer.MIN_VALUE;
        String highRentCustName = "";
        for (Map.Entry<String, Integer> entry : rentedVehicleDays.entrySet()) {
            if (entry.getValue() > highestTotalNumDay) {
                highestTotalNumDay = entry.getValue();
                highRentCustName = entry.getKey();
            }
        }
        System.out.println(highRentCustName + " : " + highestTotalNumDay);
        
        // 15. Display the top 3 customers based on total rental amount.
        ArrayList<Map.Entry<String, Double>> customerRentAmt = 
                new ArrayList<>(nameRentalAmt.entrySet());

        customerRentAmt.sort(new Comparator<Map.Entry<String, Double>>() {
            @Override
            public int compare(Entry<String, Double> e1, Entry<String, Double> e2) {
                return Double.compare(e2.getValue(), e1.getValue());
            }
        });

        System.out.println("\nDisplay the top 3 customers based on total rental amount.");
        for (int i = 0; i < 3 && i < customerRentAmt.size(); i++) {
            System.out.println(customerRentAmt.get(i).getKey() + " : " + customerRentAmt.get(i).getValue());
        }
    
    }
}
