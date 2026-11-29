import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Department_Employee_Performance_Analyzer {
    public static void main(String[] args) {
        ArrayList<String> departments = new ArrayList<>(Arrays.asList(
                "IT", "HR", "Finance", "Sales"));

        // 1. Display all department names.
        for (String dept : departments) {
            System.out.println(dept);
        }
        // System.out.println(departments);


        // 2. Store employees and their performance scores inside the nested HashMap.
        HashMap<String, HashMap<String, Integer>> employeePerformance = new HashMap<>();
        for (String dept : departments) {
            employeePerformance.put(dept, new HashMap<>());
        }


        employeePerformance.get("IT").put("Rahul", 90);
        employeePerformance.get("IT").put("Amit", 75);
        employeePerformance.get("IT").put("Sneha", 85);

        employeePerformance.get("HR").put("Priya", 80);
        employeePerformance.get("HR").put("Neha", 95);

        employeePerformance.get("Finance").put("Karan", 70);
        employeePerformance.get("Finance").put("Rohit", 80);

        employeePerformance.get("Sales").put("Pooja", 92);
        employeePerformance.get("Sales").put("Arjun", 65);


        // 3. Display all departments with their employees and scores.
        for (Map.Entry<String, HashMap<String, Integer>> entry : employeePerformance.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }


        // 4. Display employees whose performance score is greater than 80.
        // for (var emp : employeePerformance.entrySet()) {
        // if (emp.getValue().get(emp) > 80) {
        // System.out.println(emp.getKey());
        // }
        // }
        for (var deptEntry : employeePerformance.entrySet()) {
            for (var empEntry : deptEntry.getValue().entrySet()) {
                if (empEntry.getValue() > 80) {
                    System.out.println(empEntry.getKey() + " " + deptEntry.getKey() + " : " + empEntry.getValue());
                }
            }
        }


        // 5. Find the total number of employees across all departments.
        int count = 0;
        // for (var deptEntry : employeePerformance.entrySet()) {
        // for (var empEntry : deptEntry.getValue().entrySet()) {
        // count++;
        // }
        // }
        // System.out.println(count);
        for (var empMap : employeePerformance.values()) {
            count += empMap.size();
        }
        System.out.println("Total Number of Employee across All Department : " + count);


        // 6. Calculate the average performance score of each department.
        for (var dept : employeePerformance.entrySet()) {
            double total = 0;
            for (var emp : dept.getValue().entrySet()) {
                total += emp.getValue();
            }

            double avg = total / dept.getValue().size();
            System.out.println(dept.getKey() + " Average: " + avg);
        }

        // 7. Find the highest-performing employee in each department.
        for (var dept : employeePerformance.entrySet()) {
            int highest = Integer.MIN_VALUE;
            String name = "";

            for (var emp : dept.getValue().entrySet()) {
                if (emp.getValue() > highest) {
                    highest = emp.getValue();
                    name = emp.getKey();
                }
            }
            System.out.println(dept.getKey() + " -> " + name + " : " + highest);
        }


        // 8. Search for a particular employee and display their department and score.
        String empName = "Neha";
        boolean found = false;
        for (var dept : employeePerformance.entrySet()) {

            for (var emp : dept.getValue().entrySet()) {
                if (emp.getKey().equals(empName)) {
                    System.out.println(emp.getKey() + "'s Employee Deptartment is " + dept.getKey() + " : " + emp.getValue());
                    found = true;
                    break;
                }
            }
        }
        if (!found) {
            System.out.println("Employee Not Found...!");
        }
        

        // 9. Display all unique performance scores using HashSet.
        HashSet<Integer> unique = new HashSet<>();
        for (var dept : employeePerformance.entrySet()) {
            for (var emp : dept.getValue().entrySet()) {
                unique.add(emp.getValue());
            }
        }
        System.out.println(unique);


        // 10. Find the department having the highest average performance score.
        double highestAvg = Double.NEGATIVE_INFINITY;
        String bestDept = "";
        for (var dept : employeePerformance.entrySet()) {
            double total = 0;
            for (var emp : dept.getValue().entrySet()) {
                total += emp.getValue();
            }

            double avg = total / dept.getValue().size();
            if (avg > highestAvg) { 
                highestAvg = avg;
                bestDept = dept.getKey();
            }
            System.out.println(avg);
        }
        System.out.println("Highest average department: " + bestDept + " (" + highestAvg + ")");

        // for (var dept : employeePerformance.entrySet()) {
        //     double highestAvg = Integer.MIN_VALUE;
        //     double total = 0;
        //     for (var emp : dept.getValue().entrySet()) {
        //         total += emp.getValue();
        //     }

        //     double avg = total / employeePerformance.size();
        //     if (avg > highestAvg) {
        //         highestAvg = avg;
        //     }
        //     // System.out.println(avg);
        //     System.out.println(highestAvg);
        // }
    }
}
