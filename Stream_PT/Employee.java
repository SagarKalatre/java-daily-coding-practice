// package Stream_PT;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(101, "Sagar", "IT", 45000),
                new Employee(102, "Rahul", "HR", 35000),
                new Employee(103, "Amit", "IT", 60000),
                new Employee(104, "Rohit", "Finance", 50000),
                new Employee(105, "Ankit", "HR", 40000),
                new Employee(106, "Prathamesh", "IT", 75000));

        // Question 11: Find Employees Having Salary Greater Than 40000.
        System.out.println("\nQuestion 11: Find Employees Having Salary Greater Than 40000.");
        employees.stream()
                .filter(n -> n.salary > 40000)
                .forEach(n -> System.out.println(n.getName()));

        // Question 12: Print Only Employee Names.
        System.out.println("\nQuestion 12: Print Only Employee Names.");
        employees.stream()
                // .forEach(n -> System.out.println(n.getName()));
                .map(n -> n.getName())
                .forEach(System.out::println);

        // Question 13: Sort Employees By Salary (Ascending).
        System.out.println("\nQuestion 13: Sort Employees By Salary (Ascending).");
        employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .forEach(n -> System.out.println(n.getName() + " " + n.getSalary()));

        // Question 14: Find the Highest Paid Employee.
        System.out.println("\nQuestion 14: Find the Highest Paid Employee.");
        Employee max = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .get();
        System.out.println("Highest Paid Employee: " + max.getName() + " " + max.getSalary());

        // Question 15: Group Employees By Department.
        // System.out.println("\nQuestion 15: Group Employees By Department.");
        // Employee emp = employees.stream()
        // .max(Comparator.comparingDouble(Employee::getSalary))
        // .get();
        // System.out.println(emp.getDepartment());
        Map<String, List<Employee>> groupedEmployees = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        groupedEmployees.forEach((department, empList) -> {
            System.out.print(department + " : ");

            empList.forEach(e -> System.out.println(e.getName() + " "));
        });

        // Question 16: Calculate Average Salary of All Employees.
        System.out.println("\nQuestion 16: Calculate Average Salary of All Employees.");
        double avgSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);
        System.out.println("Average Salary: " + avgSalary);

        // Question 17: Find the Total Salary Department-Wise.
        System.out.println("\nQuestion 17: Find the Total Salary Department-Wise.");
        Map<String, Double> departmentSalary = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.summingDouble(Employee::getSalary)));
        departmentSalary.forEach((department, totalSalary) -> System.out.println(department + " : " + totalSalary));

        // Question 18: Find the Highest Paid Employee From Each Department.
        System.out.println("\nQuestion 18: Find the Highest Paid Employee From Each Department.");

        Map<String, Optional<Employee>> highestPaidSalary = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));

        highestPaidSalary.forEach((department, emp) -> 
        System.out.println(department + " : " + emp.get().getName() + " - " + emp.get().getSalary()));
    }

}



// // Online Java Compiler (Editor)
// // Write and run Java online using this editor.
// import java.util.*;

// class Main {
//     public static void main(String[] args) {
//         // List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35, 40);
//         // numbers.stream()
//         //     .filter(n -> n % 2 == 0)
//         //     .forEach(System.out::println);

//         List<Integer> numbers = Arrays.asList(10, 60, 30, 80, 45, 90, 20);

//         numbers.stream()
//             .filter(n -> n > 50)
//             .forEach(System.out::println);

//         // List<String> names = Arrays.asList("sagar", "rahul", "amit", "rohit");

//         // names.stream()
//         //     .map(n -> n.toUpperCase())
//         //     .forEach(System.out::println);

//         // List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

//         // int sum = numbers.stream()
//         //     .reduce(0, (a, b) -> a + b);
//         //     // .forEach(System.out::println);

//         // System.out.print("Sum : " + sum);

//         // List<Integer> numbers = Arrays.asList(45, 12, 89, 34, 5, 67);

//         // int max = numbers.stream()
//         //     .max(Integer::compareTo)
//         //     .get();

//         // int min = numbers.stream()
//         //     .min(Integer::compareTo)
//         //     .get();

//         // System.out.println("Max : " + max);
//         // System.out.println("Min : " + min);

//         // List<Integer> numbers = Arrays.asList(10, 20, 10, 30, 20, 40, 50);

//         // numbers.stream()
//         //     .distinct()
//         //     .forEach(System.out::println);


//         // List<String> names = Arrays.asList("Sagar", "Rahul", "Amit", "Rohit");

//         // names.stream()
//         //     .sorted()
//         //     .forEach(System.out::println);


//         // List<String> names = Arrays.asList("Amit", "Sagar", "Ankit", "Rahul", "Ajay");

//         // names.stream()
//         //     .filter(n -> n.startsWith("A"))
//         //     .forEach(n -> System.out.print(n + " "));


//         // List<String> names = Arrays.asList("Sagar", "Rahul", "Abhishek", "Amit", "Prathamesh");

//         // long count = names.stream()
//         //     .filter(n -> n.length() > 5)
//         //     .count();

//         // System.out.println("Count = " + count);

//         // List<Integer> numbers = Arrays.asList(10, 50, 30, 90, 70, 90, 80);

//         // int secHigh = numbers.stream()
//         //     .distinct()
//         //     .sorted(Comparator.reverseOrder())
//         //     .skip(1)
//         //     .findFirst()
//         //     .orElseThrow();

//         // System.out.print("Second Highest : " + secHigh);
        
//     }
// }























