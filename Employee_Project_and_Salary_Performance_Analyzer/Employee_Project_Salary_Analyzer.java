// package Employee_Project_and_Salary_Performance_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Employee_Project_Salary_Analyzer {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Rahul", "IT", 45000, 5));
        employees.add(new Employee(102, "Amit", "HR", 35000, 3));
        employees.add(new Employee(103, "Priya", "IT", 60000, 8));
        employees.add(new Employee(104, "Sneha", "Finance", 55000, 6));
        employees.add(new Employee(105, "Karan", "HR", 40000, 4));
        employees.add(new Employee(106, "Neha", "IT", 75000, 10));
        employees.add(new Employee(107, "Rohit", "Finance", 50000, 7));
        employees.add(new Employee(108, "Pooja", "Sales", 65000, 9));

        
        // 1. Display all employee details.
        System.out.println("\nDisplay all employee details.");
        for (Employee emp : employees) {
            System.out.println(emp);
        }
        

        // 2. Store employee names and salaries in a HashMap.
        System.out.println("\nStore employee names and salaries in a HashMap.");
        HashMap<String, Double> nameSalary = new HashMap<>();
        for (Employee emp : employees) {
            nameSalary.put(emp.name, emp.salary);
        }

        for (var ns : nameSalary.entrySet()) {
            System.out.println(ns.getKey() + " : " + ns.getValue());
        }
        
        
        // 3. Display employees whose salary is greater than ₹50,000.
        System.out.println("\nEmployees salary is greater than ₹50,000.");
        for (Employee emp : employees) {
            if (emp.salary > 50000) {
                System.out.println(emp);
            }
        }
        

        // 4. Calculate total salary of all employees.
        double totalSalary = 0;
        for (Employee emp : employees) {
            totalSalary += emp.salary;
        }

        System.out.println("\nTotal Salary: " + totalSalary);
        
        
        
        // 5. Calculate average salary of all employees.
        double avg = totalSalary / employees.size();
        System.out.println("\nAverage Salary: " + avg);
        
        

        // 6. Find the employee with the highest number of completed projects.
        int highest = Integer.MIN_VALUE;
        String name = "";
        for (Employee emp : employees) {
            if (emp.projectsCompleted > highest) {
                highest = emp.projectsCompleted;
                name = emp.name;
            }
        }
        // System.out.println(name + " : " + highest);
        System.out.println("\nEmployee: " + name + " | Projects: " + highest);
        // System.out.println("""
        // Highest Project Employee: %s
        // Completed Projects: %d
        // """.formatted(name, highest));
        
        

        // 7. Count employees department-wise using HashMap.
        HashMap<String, Integer> departmentWise = new HashMap<>();
        for (Employee emp : employees) {
            departmentWise.put(
                emp.department, 
                departmentWise.getOrDefault(emp.department, 0) + 1);
        }

        System.out.println("\nCount employees department-wise");
        for (Map.Entry<String, Integer> entry : departmentWise.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        
        // 8. Find employees who completed more than 5 projects.
        for (Employee emp : employees) {
            if (emp.projectsCompleted > 5) {
                System.out.println("Employee: " + emp.name
                + " | Department: " + emp.department
                + " | Projects: " + emp.projectsCompleted);
            }
        }
        
        
        // 9. Find unique salary amounts using HashSet and count them.
        HashSet<Double> unique = new HashSet<>();
        for (Employee emp : employees) {
            unique.add(emp.salary);
        }

        System.out.println("\nUnique Salary Amounts : " + unique);
        // for (Double salary : unique) {
        //     System.out.println("₹" + salary);
        // }
        System.out.println("Total Unique Salaries: " + unique.size());
        

        
        // 10. Sort employees by projects completed in descending order using Comparator and display the top 3 employees.
        employees.sort(new Comparator<Employee>() {

            @Override
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e2.projectsCompleted, e1.projectsCompleted);
            }
        });

        System.out.println("\nSorted BY Projects Completed descending Order.");
        for (int i = 0; i < 3; i++) {
            Employee emp = employees.get(i);

            System.out.println(
                emp.name + " | " +
                emp.department + " | " +
                emp.projectsCompleted
            );
        }    
    }
}
