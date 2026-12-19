// package Employee_Project_and_Department_Revenue_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Employee_Project_Analyzer {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(1, "Rahul", "IT", "Banking", 45000, 85));
        employees.add(new Employee(2, "Amit", "HR", "Recruitment", 35000, 72));
        employees.add(new Employee(3, "Priya", "IT", "E-Commerce", 60000, 95));
        employees.add(new Employee(4, "Sneha", "Finance", "Banking", 55000, 88));
        employees.add(new Employee(5, "Karan", "HR", "Payroll", 40000, 78));
        employees.add(new Employee(6, "Neha", "IT", "Banking", 75000, 98));
        employees.add(new Employee(7, "Rohit", "Finance", "E-Commerce", 50000, 82));
        employees.add(new Employee(8, "Pooja", "Sales", "CRM", 65000, 92));
        employees.add(new Employee(9, "Sagar", "IT", "CRM", 48000, 80));
        employees.add(new Employee(10, "Meera", "Sales", "Banking", 58000, 90));

        // 1. Display all employee details using ArrayList.
        System.out.println("\nDisplay all employee details.");
        for (Employee emp : employees) {
            System.out.println(emp);
        }
        
        // 2. Store employee name and salary in a HashMap.
        HashMap<String, Integer> nameSalary = new HashMap<>();
        for (Employee emp : employees) {
            nameSalary.put(emp.name, emp.salary);
        }

        System.out.println("\nStore employee name and salary");
        for (Map.Entry<String, Integer> entry : nameSalary.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 3. Display employees whose performance is greater than 85.
        System.out.println("\nDisplay employees whose performance is greater than 85.");
        for (Employee emp : employees) {
            if (emp.performance > 85) {
                System.out.println(emp);
            }
        }
        
        // 4. Calculate total salary and average salary of all employees.
        int total = 0;
        for (Employee emp : employees) {
            total += emp.salary;
        }
        System.out.println("\nTotal Salary: " + total);

        double avg = (double) total / employees.size();

        System.out.println("\nAverage Salary: " + avg);
        
        // 5. Find the highest-paid employee. Display name, department, and salary.
        Employee highestPaidEmp = null;
        for (Employee emp : employees) {
            if (highestPaidEmp == null || emp.salary > highestPaidEmp.salary) {
                highestPaidEmp = emp;
            }
        }
        if (highestPaidEmp != null) {
            System.out.println("\n=== Highest Paid Employee ===");
            System.out.println("Employee Name : " + highestPaidEmp.name);
            System.out.println("Department    : " + highestPaidEmp.department);
            System.out.println("Salary        : ₹" + highestPaidEmp.salary);
            System.out.println("=============================");
        } else {
            System.out.println("No Employee found!");
        }

        // int highestSalaryEmp = Integer.MIN_VALUE;
        // String EmpName = "";
        // String EmpDept = "";
        // for (Employee emp : employees) {
        //     if (emp.salary > highestSalaryEmp) {
        //         highestSalaryEmp = emp.salary;
        //         EmpName = emp.name;
        //         EmpDept = emp.department;
        //     }
        // }
        // System.out.println("Highest Paid Employee is : " + EmpName + ", Department : " + EmpDept + ", Salary : " + highestSalaryEmp);
        
        // 6. Count employees in each department using HashMap.
        HashMap<String, Integer> empDept = new HashMap<>();
        for (Employee emp : employees) {
            empDept.put(emp.department, empDept.getOrDefault(emp.department, 0) + 1);
        }

        System.out.println("\nCount employees in each department.");
        for (Map.Entry<String, Integer> entry : empDept.entrySet()) {
            System.out.println("Department : " + entry.getKey()
                + " | Employee Count : " + entry.getValue());
        }
        
        // 7. Calculate total salary for each department.
        HashMap<String, Integer> salaryDept = new HashMap<>();
        for (Employee emp : employees) {
            salaryDept.put(
                emp.department, 
                salaryDept.getOrDefault(emp.department, 0) + emp.salary
            );
        }

        System.out.println("\nTotal salary of each department.");
        for (Map.Entry<String, Integer> entry : salaryDept.entrySet()) {
            System.out.println("Department : " + entry.getKey()
                + " | Total Salary : ₹" + entry.getValue());
        }
        
        // 8. Find the department with the highest average performance.
        HashMap<String, Integer> departmentTotalPerformance = new HashMap<>();
        HashMap<String, Integer> departmentEmployeeCount = new HashMap<>();

        for (Employee emp : employees) {
            departmentTotalPerformance.put(
                emp.department, 
                departmentTotalPerformance.getOrDefault(emp.department, 0) + emp.performance
            );

            departmentEmployeeCount.put(
                emp.department, 
                departmentEmployeeCount.getOrDefault(emp.department, 0) + 1
            );
        }
        
        double highestAvgPerfor = Double.MIN_VALUE;
        String highestAvgDept = "";
        System.out.println("\nHighest Average Performance");

        for (Map.Entry<String, Integer> entry : departmentTotalPerformance.entrySet()) { 
            
            double avgPerf = (double) entry.getValue() / departmentEmployeeCount.get(entry.getKey());
            if (avgPerf > highestAvgPerfor) {
                highestAvgPerfor = avgPerf;
                highestAvgDept = entry.getKey();
            }
        }
        System.out.println("Department : " + highestAvgDept);
        System.out.println("Average Performance : " + highestAvgPerfor);
        
        // 9. Find all unique project names using HashSet and display their count.
        HashSet<String> unique = new HashSet<>();
        for (Employee emp : employees) {
            unique.add(emp.project);
        }
        System.out.println("\nUnique Project Name  : " + unique);
        System.out.println("Unique Project Count : " + unique.size());
        
        // 10. Sort employees by salary in descending order and display the top 3 highest-paid employees.
        employees.sort(new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return Integer.compare(e2.salary, e1.salary);
            }
        });

        System.out.println("\ntop 3 highest-paid employees.");
        int count = 0;
        for (Employee emp : employees) {
            if (count < 3) {
                System.out.println(
                    "Name       : " + emp.name + 
                    "\nDepartment : " + emp.department +
                    "\nSalary     : ₹" + emp.salary
                );
                System.out.println("---------------------");
                count++;
            }
        }
    }
}
