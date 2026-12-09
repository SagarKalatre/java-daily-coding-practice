// package Employee_Department_Salary_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;

public class Employee_Department_Salary_Analyzer {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Rahul", "IT", 45000));
        employees.add(new Employee(102, "Amit", "HR", 35000));
        employees.add(new Employee(103, "Priya", "IT", 60000));
        employees.add(new Employee(104, "Sneha", "Finance", 55000));
        employees.add(new Employee(105, "Karan", "HR", 40000));
        employees.add(new Employee(106, "Neha", "IT", 75000));
        employees.add(new Employee(107, "Rohit", "Finance", 50000));
        employees.add(new Employee(108, "Pooja", "Sales", 65000));
        employees.add(new Employee(109, "Vishal", "Sales", 30000));
        employees.add(new Employee(110, "Sagar", "Finance", 45000));


        // 1	Display all employee details.	ArrayList
        for (Employee emp : employees) 
            System.out.println(emp);
        

        // 2	Store employee name and salary in a HashMap.	HashMap
        HashMap<String, Double> map = new HashMap<>();
        for (Employee emp : employees) {
            map.put(emp.name, emp.salary);
        }
        System.err.println("\nEmployee Name and Salary Sotre int HashMap...");
        for (var ns : map.entrySet()) {
            System.out.println(ns.getKey() + " : " + ns.getValue());
        }
        

        // 3	Display employees whose salary is above ₹50,000.	Filtering
        System.out.println("\nEmployees earning above ₹50,000:");
        for (Employee emp : employees) {
            if (emp.salary > 50000) {
                System.out.println("Name: " + emp.name + " | Salary: ₹" + emp.salary);
            }
        }
        
        
        // 4	Calculate total salary department-wise.	HashMap
        HashMap<String, Double> department_wise = new HashMap<>();
        for (Employee emp : employees) {
            String dept = emp.department;

            if (department_wise.containsKey(dept)) {
                department_wise.put(dept, department_wise.get(dept) + emp.salary);
            } else {
                department_wise.put(dept, emp.salary);
            }
        }

        System.out.println("\nCalculate total salary department-wise.");
        for (var dw : department_wise.entrySet()) {
            System.out.println("Department : " + dw.getKey() + " | Total Salary : ₹" + dw.getValue());
        }
        

        // 5	Find the average salary of each department.	HashMap
        HashMap<String, Double> deptTotalSalary = new HashMap<>();
        HashMap<String, Integer> deptEmpCount = new HashMap<>();

        for (Employee emp : employees) {
            String dept = emp.department;

            deptTotalSalary.put(dept, deptTotalSalary.getOrDefault(dept, 0.0) + emp.salary);
            deptEmpCount.put(dept, deptEmpCount.getOrDefault(dept, 0) + 1);
        }

        System.out.println("\nAverage Salary of each department...");
        for (String dept : deptTotalSalary.keySet()) {
            double total = deptTotalSalary.get(dept);
            int count = deptEmpCount.get(dept);

            double avg = total / count;
            System.out.println("Department : " + dept + ", Avarage Salary is. : " + avg);
        }

        
        
        // 6	Find the highest-paid employee in each department.	Nested logic
        // HashMap<String, Employee> highest_paid = new HashMap<>();

        // for (Employee emp : employees) {
        //     String dept = emp.department;

        //     if (!department_wise.containsKey(dept) || emp.salary > highest_paid.get(dept).salary) { 
        //         highest_paid.put(dept, emp);
        //     }
        // }

        // for (var entry : highest_paid.entrySet()) {
        //     Employee topEmp = entry.getValue();
        //     System.out.println("Department: " + entry.getKey() + " | Highest Paid: " + topEmp.name + " (₹" + topEmp.salary + ")");
        // }

        HashSet<String> departments = new HashSet<>();
        for (Employee emp : employees) {
            departments.add(emp.department);
        }

        System.out.println();
        for (String dept : departments) {
            Employee highest = null;

            for (Employee emp : employees) {
                if (emp.department.equals(dept)) {
                    if (highest == null || emp.salary > highest.salary) {
                        highest = emp;
                    }
                }
            }
            System.out.println(dept + " : " + highest.name + " - " + highest.salary);
        }
        
        
        // 7	Count employees in each department.	getOrDefault()
        HashMap<String, Integer> deptCount = new HashMap<>();
        
        for (Employee emp : employees) {
            deptCount.put(emp.department, deptCount.getOrDefault(emp.department, 0) + 1);
        }
        System.out.println("\nemployees in each department");
        for (String dept : deptCount.keySet()) {
            System.out.println(dept + " : " + deptCount.get(dept));
        }
        
        
        // 8	Find departments having more than 2 employees.	HashMap
        HashMap<String, Integer> empCount = new HashMap<>();

        for (Employee emp : employees) {
            empCount.put(emp.department, empCount.getOrDefault(emp.department, 0) + 1);
        }

        System.out.println("\ndepartments having more than 2 employees.");
        for (var e : empCount.entrySet()) {
            if (e.getValue() > 2)  {
                System.out.println(e.getKey() + " : " + e.getValue());
            }
        }
        
        
        // 9	Sort employees by salary in descending order.	Comparator
        employees.sort(new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e2.salary, e1.salary);
            }
        });
        System.out.println("\nSorted employees by salary in descending order");
        for (Employee emp : employees) {
            System.out.println(emp);
        }
        
        
        // 10	Find the top 3 departments based on total salary.	Comparator + HashMap
        HashMap<String, Double> deptSalary = new HashMap<>();
        for (Employee emp : employees) {
            deptSalary.put(emp.department, 
                deptSalary.getOrDefault(emp.department, 0.0) + emp.salary
            );
        }

        ArrayList<String> depart = new ArrayList<>(deptSalary.keySet());

        depart.sort(new Comparator<String>() {
            @Override
            public int compare(String e1, String e2) {
                return Double.compare(deptSalary.get(e2), deptSalary.get(e1));
            }
        });
    
        System.out.println();
        for (int i = 0; i < 3 && i < depart.size(); i++) {
            String dept = depart.get(i);

            System.out.println(dept + " : " + deptSalary.get(dept));
        }
    }
}
