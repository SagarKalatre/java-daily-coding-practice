// package Employee_Performance_And_Salary_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;

public class Employee_Performance_Salary_Analyzer {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Rahul", "IT", 45000, 90));
        employees.add(new Employee(102, "Amit", "HR", 30000, 75));
        employees.add(new Employee(103, "Priya", "IT", 55000, 95));
        employees.add(new Employee(104, "Sneha", "Finance", 40000, 85));
        employees.add(new Employee(105, "Karan", "HR", 35000, 80));
        employees.add(new Employee(106, "Neha", "Finance", 60000, 92));
        employees.add(new Employee(107, "Rohit", "IT", 50000, 88));
        employees.add(new Employee(108, "Pooja", "Sales", 42000, 95));

        // Display all employee details.
        for (Employee e : employees) {
            System.out.println(e);
        }


        // Store employee names and salaries in a HashMap.
        HashMap<String, Double> employeeSalary = new HashMap<>();
        for (Employee e : employees) {
            employeeSalary.put(e.name, e.salary);
        }
        System.out.println(employeeSalary);


        // Display employees earning more than ₹40,000.
        System.out.println("Display employees earning more than ₹40,000.");
        for (Employee e : employees) {
            if (e.salary > 40000) {
                System.out.println(e);
            }
        }


        // Calculate the total salary of all employees.
        double totalSalary = 0;
        for (Employee e : employees) {
            totalSalary += e.salary;
        }
        System.out.println("Total Salary: ₹" + totalSalary);


        // Calculate the average employee salary.
        double calcAvgSal = 0;

        for (Employee e : employees) {
            calcAvgSal += e.salary;
        }
        double averageSalary = calcAvgSal / employees.size();
        System.out.println("Average Salary: ₹" + averageSalary);


        // Find the employee with the highest salary.
        double highest = Double.MIN_VALUE;
        String name = "";
        for (Employee e : employees) {
            if (e.salary > highest) {
                highest = e.salary;
                name = e.name;
            }
        }
        System.out.println("Employee Highest Salary : " + name + " : " + highest);


        // Count employees department-wise using HashMap.
        HashMap<String, Integer> dept_wise = new HashMap<>();
        for (Employee emp : employees) {
            String dept = emp.department;

            if (dept_wise.containsKey(dept)) {
                dept_wise.put(dept, dept_wise.get(dept) + 1);
            } else {
                dept_wise.put(dept, 1);
            }
        }
        for (var dp : dept_wise.entrySet()) {
            System.out.println("Department: " + dp.getKey() + " | Total Employees: " + dp.getValue());
        }


        // Find all unique salary values using HashSet.
        HashSet<Double> uniqueSalary = new HashSet<>();
        for (Employee emp : employees) {
            uniqueSalary.add(emp.salary);
        }
        System.out.println("\nUnique Employee Salaries:");
        for (Double salary : uniqueSalary) {
            System.out.println("₹" + salary);
        }


        // Sort employees by salary in descending order using Comparator.
        employees.sort(new Comparator<Employee>() {
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e2.salary, e1.salary);
            }
        });

        for (Employee emp : employees) {
            System.out.println(emp);
        }

        // employees.sort(Comparator.comparingDouble((Employee e) -> e.salary).reversed());
        // for (Employee emp : employees) {
        //     System.out.println(emp);
        // }


        // Find the top 3 employees based on performance scores.
        employees.sort(new Comparator<Employee>() {
            public int compare(Employee e1, Employee e2) {
                return Integer.compare(e2.performance, e1.performance);
            }
        });
        System.out.println("\nTop 3 Employees Based on Performance:");
        int count = 0;
        for (Employee emp : employees) {    
            if (count == 3) {
                break;
            }
            System.out.println(emp);
            count++;
        }
    }
}
