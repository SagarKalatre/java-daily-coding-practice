// package Hospital_Management_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import javax.swing.Painter;

public class Hospital_Management_Analyzer {
    public static void main(String[] args) {
        ArrayList<Patient> patients = new ArrayList<>();

        patients.add(new Patient(101, "Rahul", "Cardiology", "Dr. Sharma", 45000, 5));
        patients.add(new Patient(102, "Amit", "Neurology", "Dr. Patil", 65000, 8));
        patients.add(new Patient(103, "Priya", "Cardiology", "Dr. Sharma", 35000, 4));
        patients.add(new Patient(104, "Sneha", "Orthopedics", "Dr. Joshi", 55000, 7));
        patients.add(new Patient(105, "Karan", "Neurology", "Dr. Patil", 25000, 3));
        patients.add(new Patient(106, "Neha", "Cardiology", "Dr. Mehta", 75000, 10));
        patients.add(new Patient(107, "Rohit", "Orthopedics", "Dr. Joshi", 40000, 6));
        patients.add(new Patient(108, "Pooja", "General", "Dr. Desai", 15000, 2));
        patients.add(new Patient(109, "Sagar", "General", "Dr. Desai", 20000, 3));
        patients.add(new Patient(110, "Meera", "Neurology", "Dr. Patil", 80000, 12));


        // 1. Display all patient details.
        System.out.println("\nDisplay all patient details.");
        for (Patient pt : patients) {
            System.out.println(pt);
        }

        
        // 2. Store patient names and bill amounts in a HashMap.
        HashMap<String, Double> nameBill = new HashMap<>();
        for (Patient pt : patients) {
            nameBill.put(pt.patientName, pt.billAmount);
        }

        System.out.println("\nPatient names and bill amounts");
        for (Map.Entry<String, Double> entry : nameBill.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        

        // 3. Display patients whose bill amount is greater than ₹40,000.
        System.out.println("\nDisplay patients whose bill amount is greater than ₹40,000.");
        for (Patient pt : patients) {
            if (pt.billAmount > 40000) {
                System.out.println(pt);
            }
        }

        
        // 4. Calculate total hospital revenue.
        double totalHospitalRevenue = 0.0;
        for (Patient pt : patients) {
            totalHospitalRevenue += pt.billAmount;
        }
        System.out.println("\nTotal hospital revenue are : " + totalHospitalRevenue);
        

        // 5. Find the patient with the highest bill amount.
        double highestBillAmount = Double.MIN_VALUE;
        String highestBillName = "";
        for (Patient pt : patients) {
            if (pt.billAmount > highestBillAmount) {
                highestBillAmount = pt.billAmount;
                highestBillName = pt.patientName;
            }
        }
        System.out.println("\n" + highestBillName + " patient with the highest bill amount is " + highestBillAmount);
        

        // 6. Count patients in each department using HashMap.
        HashMap<String, Integer> patientDept = new HashMap<>();
        for (Patient pt : patients) {
            patientDept.put(pt.department, patientDept.getOrDefault(pt.department, 0) + 1);
        }

        System.out.println("\nPatients in each department.");
        for (Map.Entry<String, Integer> entry : patientDept.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        
        // 7. Calculate average bill amount for each department.
        HashMap<String, Double> totalBill = new HashMap<>();
        HashMap<String, Integer> patientCount = new HashMap<>();
        for (Patient pt : patients) {
            
            totalBill.put(
                pt.department, 
                totalBill.getOrDefault(pt.department, 0.0) + pt.billAmount
            );

            patientCount.put(
                pt.department, 
                patientCount.getOrDefault(pt.department, 0) + 1
            );
        }

        System.out.println();
        for (Map.Entry<String, Double> entry : totalBill.entrySet()) {
            double avg = (double) entry.getValue() / patientCount.get(entry.getKey());
            System.out.println(entry.getKey() + " : " + avg);
        }

        
        // 8. Find the department with the highest total revenue.
        double higtestDeptRevenue = Double.MIN_VALUE;
        String highestDeptName = "";
        for (Map.Entry<String, Double> entry : totalBill.entrySet()) {
            if (entry.getValue() > higtestDeptRevenue) {
                higtestDeptRevenue = entry.getValue();
                highestDeptName = entry.getKey();
            }
        }
        System.out.println("\n" + highestDeptName + " department with the highest total revenue are " + higtestDeptRevenue);
        

        // 9. Find all unique doctors using HashSet and display their count.\
        HashSet<String> unique = new HashSet<>();
        for (Patient pt : patients) {
            unique.add(pt.doctorName);
        }
        System.out.println("\nUnique doctors " + unique);
        System.out.println("Doctors Count : " + unique.size());
        

        // 10. Sort patients by treatment days in descending order and display the top 3 patients.
        patients.sort(new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                return Integer.compare(p2.treatmentDays, p1.treatmentDays);
            }
        });

        System.out.println();
        int count = 0;
        for (Patient pt : patients) {
            if (count < 3) {
                System.out.println(pt);
                count++;
            }
        }

        
        // 11. Calculate total treatment days for all patients.
        int totalTreatmentDays = 0;
        for (Patient pt : patients) {
            totalTreatmentDays += pt.treatmentDays;
        }
        System.out.println("\nTotal treatment Days : " + totalTreatmentDays);
        

        // 12. Find the patient with the longest treatment duration.
        int longestTreatmentDuration = Integer.MIN_VALUE;
        String longestPatientName = "";
        for (Patient pt : patients) {
            if (pt.treatmentDays > longestTreatmentDuration) {
                longestTreatmentDuration = pt.treatmentDays;
                longestPatientName = pt.patientName;
            }
        }
        System.out.println("\n" + longestPatientName + " patient with the longest treatment duration are " + longestTreatmentDuration);
        

        // 13. Calculate total revenue generated by each doctor using HashMap.
        HashMap<String, Double> doctorRevenue = new HashMap<>();
        for (Patient pt : patients) {
            doctorRevenue.put(pt.doctorName, doctorRevenue.getOrDefault(pt.doctorName, 0.0) + pt.billAmount);
        }

        System.out.println();
        for (Map.Entry<String, Double> entry : doctorRevenue.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        
        // 14. Find the doctor with the highest total revenue.
        double doctorHighestRevenue = Double.MIN_VALUE;
        String doctorHighestName = "";
        for (Map.Entry<String, Double> entry : doctorRevenue.entrySet()) {
            if (entry.getValue() > doctorHighestRevenue) {
                doctorHighestRevenue = entry.getValue();
                doctorHighestName = entry.getKey();
            }
        }
        System.out.println("\n" + doctorHighestName + " doctor with the highest total revenue is " + doctorHighestRevenue);
        
        // 15. Find the department with the highest average treatment days.
        HashMap<String, Integer> totalDays = new HashMap<>();
        HashMap<String, Integer> patientCounts = new HashMap<>();

        for (Patient pt : patients) {
            totalDays.put(
                pt.department, 
                totalDays.getOrDefault(pt.department, 0) + pt.treatmentDays
            );

            patientCounts.put(
                pt.department, 
                patientCounts.getOrDefault(pt.department, 0) + 1
            );
        }

        System.out.println();
        double highestAvgTratDay = Double.MIN_VALUE;
        String highDeptName = "";
        for (Map.Entry<String, Integer> entry : totalDays.entrySet()) {
            double avgTratDay = (double) entry.getValue() / patientCounts.get(entry.getKey());
            if (avgTratDay > highestAvgTratDay) {
                highestAvgTratDay = avgTratDay;
                highDeptName = entry.getKey();
            }
        }
        System.out.println("\n" + highDeptName + " : " + highestAvgTratDay);
    
    }
}
