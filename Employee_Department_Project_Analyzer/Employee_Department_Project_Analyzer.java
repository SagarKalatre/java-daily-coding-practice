// package Employee_Department_Project_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;


public class Employee_Department_Project_Analyzer {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Rahul", "IT", "Banking", 45000, 85));
        employees.add(new Employee(102, "Amit", "HR", "Recruitment", 35000, 72));
        employees.add(new Employee(103, "Priya", "IT", "E-Commerce", 60000, 95));
        employees.add(new Employee(104, "Sneha", "Finance", "Banking", 55000, 88));
        employees.add(new Employee(105, "Karan", "HR", "Payroll", 40000, 78));
        employees.add(new Employee(106, "Neha", "IT", "Banking", 75000, 98));
        employees.add(new Employee(107, "Rohit", "Finance", "E-Commerce", 50000, 82));
        employees.add(new Employee(108, "Pooja", "Sales", "CRM", 65000, 92));
        employees.add(new Employee(109, "Sagar", "IT", "CRM", 48000, 80));
        employees.add(new Employee(110, "Meera", "Sales", "Banking", 58000, 90));
        
        // Part A — Employee Analysis
        
        // 1. Display all employee details.
        System.out.println("\nDisplay all employee details.");
        for (Employee emp : employees) {
            System.out.println(emp);
        }
        
        
        // 2. Store employee names and salaries in a HashMap.
        HashMap<String, Integer> nameSal = new HashMap<>();
        for (Employee emp : employees) {
            nameSal.put(emp.name, emp.salary);
        }
        
        System.out.println("\nEmployee names and salaries Store in a HashMap.");
        for (Map.Entry<String, Integer> entry : nameSal.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        
        // 3. Display employees whose performance is greater than 85.
        System.out.println("\nEmployees whose performance is greater than 85.");
        for (Employee emp : employees) {
            if (emp.performance > 85) {
                System.out.println(emp);
            }
        }
        
        
        // 4. Calculate total and average salary.
        int totalSalary = 0;
        for (Employee emp : employees) {
            totalSalary += emp.salary;
        }
        System.out.println("\nTotal Salary   : " + totalSalary);
        
        // int avg = totalSalary / employees.size();
        double avg = (double) totalSalary / employees.size();
        System.out.println("Average Salary : " + avg);
        
        
        // 5. Find the highest-paid employee (name + salary).
        int highestPaidSalary = Integer.MIN_VALUE;
        String empName = "";
        for (Employee emp : employees) {
            if (emp.salary > highestPaidSalary) {
                highestPaidSalary = emp.salary;
                empName = emp.name;
            }
        }
        System.out.println("highest-paid employee name " + empName + ", and his salary " + highestPaidSalary);
        
        
        
        // Part B — Department Analysis
        
        // 6. Count employees department-wise using HashMap and getOrDefault().
        HashMap<String, Integer> deptWise = new HashMap<>();
        for (Employee emp : employees) {
            deptWise.put(emp.department, deptWise.getOrDefault(emp.department, 0) + 1);
        }

        System.out.println("\nCount employees department-wise");
        for (Map.Entry<String, Integer> entry : deptWise.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        
        // 7. Calculate average salary department-wise.
        HashMap<String, Integer> averageSalary = new HashMap<>();
        HashMap<String, Integer> deptCount = new HashMap<>();
        
        for (Employee emp : employees) {
            averageSalary.put(
                emp.department, 
                averageSalary.getOrDefault(emp.department, 0) + emp.salary
            );

            deptCount.put(
                emp.department, 
                deptCount.getOrDefault(emp.department, 0) + 1
            );
        }

        System.out.println("\nCalculated average salary department-wise.");
        for (Map.Entry<String, Integer> entry : averageSalary.entrySet()) {
            
            // double total = entry.getValue();
            // double count = deptCount.get(entry.getKey());
            // double deptAvg = total / count;
            
            double deptAvg = (double) entry.getValue() / deptCount.get(entry.getKey());
            
            System.out.println(entry.getKey() + " : " + deptAvg);
        }
        
        
        
        // 8. Find the department with the highest average salary.
        double highestAvgSalary = Double.MIN_VALUE;
        String deptName = "";
        for (Map.Entry<String, Integer> entry : averageSalary.entrySet()) {
            double highAvgSal = (double) entry.getValue() / deptCount.get(entry.getKey());

            if (highAvgSal > highestAvgSalary) {
                highestAvgSalary = highAvgSal;
                deptName = entry.getKey();
            }
        }
        System.out.println();
        System.out.println(deptName + "'s Department with the highest average salary : " + highestAvgSalary);

        
        
        // Part C — Project Analysis
        
        // 9. Find unique project names using HashSet and count them.
        HashSet<String> unique = new HashSet<>();
        for (Employee emp : employees) {
            unique.add(emp.project);
        }

        System.out.println("\nProject name  : " + unique);
        System.out.println("Project Count : " + unique.size());
        
        
        
        // 10. Sort employees by performance in descending order using Comparator and display the top 3.
        employees.sort(new Comparator<Employee>() {

            @Override
            public int compare(Employee e1, Employee e2) {
                return Integer.compare(e2.performance, e1.performance);
            }
        });

        System.out.println();
        int count = 0;
        for (Employee emp : employees) {
            if (count < 3) {
                System.out.println(emp);
                count++;        
            }
        }
        
    }
}
