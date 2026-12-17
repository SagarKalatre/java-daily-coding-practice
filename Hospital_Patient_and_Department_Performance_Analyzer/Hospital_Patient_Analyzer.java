// package Hospital_Patient_and_Department_Performance_Analyzer;
import java.util.*;

public class Hospital_Patient_Analyzer {
    public static void main(String[] args) {

        ArrayList<Patient> patients = new ArrayList<>();

        patients.add(new Patient(1, "Rahul", "Cardiology", "Dr. Sharma", 45000, 5));
        patients.add(new Patient(2, "Amit", "Neurology", "Dr. Patil", 65000, 8));
        patients.add(new Patient(3, "Priya", "Cardiology", "Dr. Sharma", 35000, 4));
        patients.add(new Patient(4, "Sneha", "Orthopedics", "Dr. Joshi", 55000, 7));
        patients.add(new Patient(5, "Karan", "Neurology", "Dr. Patil", 25000, 3));
        patients.add(new Patient(6, "Neha", "Cardiology", "Dr. Mehta", 75000, 10));
        patients.add(new Patient(7, "Rohit", "Orthopedics", "Dr. Joshi", 40000, 6));
        patients.add(new Patient(8, "Pooja", "General", "Dr. Desai", 15000, 2));
        patients.add(new Patient(9, "Sagar", "General", "Dr. Desai", 20000, 3));
        patients.add(new Patient(10, "Meera", "Neurology", "Dr. Patil", 80000, 12));

        
        // 1. Display all patient details using ArrayList.
        System.out.println("\nDisplay all patient details");
        for (Patient pt : patients) {
            System.out.println(pt);
        }

        // 2. Store patient name and bill amount in a HashMap.
        HashMap<String, Integer> nameBillAmt = new HashMap<>();
        for (Patient pt : patients) {
            nameBillAmt.put(pt.name, pt.billAmount);
        }

        System.out.println("\nPatient name and bill amount");
        for (Map.Entry<String, Integer> entry : nameBillAmt.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        
        // 3. Display patients whose bill amount is greater than ₹40,000.
        System.out.println("\nPatients bill amount is greater than ₹40,000.");
        for (Patient pt : patients) {
            if (pt.billAmount > 40000) {
                System.out.println(pt);
            }
        }
        
        // 4. Calculate the total hospital revenue.
        int toalRevenue = 0;
        for (Patient pt : patients) {
            toalRevenue += pt.billAmount;
        }
        System.out.println("\nTotal hospital revenue is : " + toalRevenue);
        

        // 5. Find the patient with the highest bill amount. Display name and amount.
        int highestBillAmt = Integer.MIN_VALUE;
        String highestBillname = "";

        for (Patient pt : patients) {
            if (pt.billAmount > highestBillAmt) {
                highestBillAmt = pt.billAmount;
                highestBillname = pt.name;
            }
        }
        System.out.println("Patient with Highest Bill: " + highestBillname + " | Bill Amount: ₹" + highestBillAmt);
        

        // 6. Count patients in each department using HashMap.
        HashMap<String, Integer> deptCount = new HashMap<>();

        for (Patient pt : patients) {
            deptCount.put(pt.department, deptCount.getOrDefault(pt.department, 0) + 1);
        }

        System.out.println();
        for (Map.Entry<String, Integer> entry : deptCount.entrySet()) {
            System.out.println("Department: " + entry.getKey() +
                   " | Total Patients: " + entry.getValue());
        }

        
        // 7. Calculate the average bill amount for each department.
        HashMap<String, Integer> deptTotalBill = new HashMap<>();
        for (Patient pt : patients) {
            deptTotalBill.put(
                pt.department, 
                deptTotalBill.getOrDefault(pt.department, 0) + pt.billAmount);
        }

        System.out.println();
        for (Map.Entry<String, Integer> entry : deptTotalBill.entrySet()) {
            // int total = entry.getValue();
            // int count = deptCount.get(entry.getKey());
            // double avg = (double) total / count;

            double avg = (double) entry.getValue() / deptCount.get(entry.getKey());
            
            System.out.println("Department: " + entry.getKey()
            + " | Average Bill: " + avg);
        }
        

        // 8. Find the department with the highest total revenue.
        int highestTotalRevenue = Integer.MIN_VALUE;
        String highestDept = "";
        for (Map.Entry<String, Integer> entry : deptTotalBill.entrySet()) {
            if (entry.getValue() > highestTotalRevenue) {
                highestTotalRevenue = entry.getValue();
                highestDept = entry.getKey();
            }
        }
        System.out.println("\nTop Revenue Generating Department: " + highestDept
        + " (Revenue: ₹" + highestTotalRevenue + ")");
        
        
        // 9. Find all unique doctors using HashSet.
        HashSet<String> uniqueDr = new HashSet<>();
        for (Patient pt : patients) {
            uniqueDr.add(pt.doctor);
        }
        System.out.println("\nUnique Doctors Available: " + uniqueDr);
        

        // 10. Sort patients by treatment days in descending order and display the top 3 patients.
        patients.sort(new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                return Integer.compare(p2.treatmentDays, p1.treatmentDays);
            }
        });

        System.out.println("\nTop 3 Patients Based on Treatment Days:");
        int count = 0;
        for (Patient pt : patients) {
            if (count < 3) {
                System.out.println(pt);
                count++;
            }
        }

    }
}