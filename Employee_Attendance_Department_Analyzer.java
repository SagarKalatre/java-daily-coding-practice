import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;


public class Employee_Attendance_Department_Analyzer {
    public static void main(String[] args) {
        ArrayList<String> departments = new ArrayList<>(
            Arrays.asList("IT", "HR", "Finance", "Sales")
        );
        
        // Display all department names.
        System.out.println(departments);


        
        // Store employee attendance days department-wise.
        HashMap<String, HashMap<String, Integer>> attendance = new HashMap<>();
        for (String dept : departments) {
            attendance.put(dept, new HashMap<>());
        }

        attendance.get("IT").put("Rahul", 21);
        attendance.get("IT").put("Omakr", 10);
        attendance.get("IT").put("Vishal", 23);

        attendance.get("HR").put("Jeevan", 18);
        attendance.get("HR").put("Sagar", 24);

        attendance.get("Finance").put("Ved", 20);
        attendance.get("Finance").put("Ashish", 21);
        attendance.get("Finance").put("Naresh", 21);

        attendance.get("Sales").put("Tejas", 23);
        attendance.get("Sales").put("Ram", 22);
        attendance.get("Sales").put("Rohit", 20);
        

        // Display all departments with their employees and attendance.
        for (String dept : departments) {
            HashMap<String, Integer> employees = attendance.get(dept);

            for (var emp : employees.entrySet()) {
                System.out.println("Department : " + dept + ", Employees " + emp.getKey() + " : " + emp.getValue());
            }
            System.out.println();
        }



        // Display employees who attended more than 20 days.
        for (String dept : departments) {
            HashMap<String, Integer> employees = attendance.get(dept);
            if (employees != null) {
                for (var emp : employees.entrySet()) {
                    if (emp.getValue() > 20) {
                        System.out.println(emp.getKey() + " (" + dept + ") : " + emp.getValue() + " days");
                    }
                }
            } else {
                System.out.println("Not buddy attendance more the 20 days...!");
            }
        }



        // Calculate total attendance days for each department.
        for (String dept : departments) {
            int total = 0;
            HashMap<String, Integer> employees = attendance.get(dept);
            if (employees != null) {
                for (int amount : employees.values()) {
                    total += amount;
                }
            }
            System.out.println(dept + " Total Attendance : " + total);
        }



        // Calculate the overall average attendance per employee.
        double total = 0;
        int count = 0;
        for (String dept : departments) {
            HashMap<String, Integer> employees = attendance.get(dept);

            if (employees != null) {
                for (int amount : employees.values()) {
                    total += amount;
                    count++;
                }
            }
        }
        double avg = total / count;
        System.out.printf("Overall Average Attendance : %.2f days%n", avg);
        


        // Find the employee with the highest attendance in each department.
        for (String dept : departments) {
            int highestAttendance = Integer.MIN_VALUE;
            String name = "";

            HashMap<String, Integer> employees = attendance.get(dept);

            if (employees != null) {
                for (var emp : employees.entrySet()) {
                    if (emp.getValue() > highestAttendance) {
                        highestAttendance = emp.getValue();
                        name = emp.getKey();
                    }
                }
            }
            System.out.println(dept + " Highest Attendance Employee is : " + name + " (" + highestAttendance + " days)");
        }



        // Search for an employee named "Rahul" across all departments.
        String searchName = "Rahul";
        boolean found = false;
        for (String dept : departments) {
            HashMap<String, Integer> employees = attendance.get(dept);

            if (employees != null && employees.containsKey(searchName)) {
                System.out.println(searchName + "'s Department is " + dept + " (" + employees.get(searchName) + " days)");
                found = true;
            }
            // for (var emp : employees.entrySet()) {
            //     if (emp.getKey().equals(searchName)) {
            //         System.out.println(searchName + "'s Department is " + dept);
            //     }
            // }
        }
        if (!found) {
            System.out.println("Employee Not Found...!");
        }



        // Find all unique attendance-day values using HashSet.
        HashSet<Integer> unique = new HashSet<>();
        for (String dept : departments) {
            HashMap<String, Integer> employees = attendance.get(dept);
            unique.addAll(employees.values());
        }
        System.out.println("Unique Attendance Days is : " + unique);
        System.out.println("Total Unique Attendance Days is : " + unique.size());



        // Find the department with the highest average attendance.
        double highestAvg = Double.MIN_VALUE;
        String highestDept = "";
        for (String dept : departments) {
            HashMap<String, Integer> employees = attendance.get(dept);

            // if (employees != null && !employees.isEmpty()) {
            //     double totals = 0;
            //     for (int amount : employees.values()) {
            //         totals += amount;
            //     }

            //     double avgAttend = totals / employees.size();

            //     if (avgAttend > highestAvg) {
            //         highestAvg = avgAttend;
            //         highestDept = dept;
            //     }
            // }

            double totals = 0;
            if (employees != null) {
                for (int amount : employees.values()) { 
                    totals += amount;
                }
                double AvgAttendance = totals / employees.size();
                if (AvgAttendance > highestAvg) {
                    highestAvg = AvgAttendance;
                    highestDept = dept;
                }
            }
        }
        // System.out.println("Department with Highest Average : " + highestDept + " : " + highestAvg);
        System.out.printf("Department with Highest Average : %s : %.2f%n", highestDept, highestAvg);

        // if (!highestDept.isEmpty()) {
        //     System.out.printf("Department with Highest Average : %s : %.2f%n", highestDept, highestAvg);
        // } else {
        //     System.out.println("No attendance records available.");
        // }
    }
}
