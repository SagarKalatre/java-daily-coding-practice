// package Employee_Performance_And_Salary_Analyzer;

public class Employee {
    int id;
    String name;
    String department;
    double salary;
    int performance;

    public Employee(int id, String name, String department, double salary, int performance) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.performance = performance;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + 
               ", name=" + name + 
               ", department=" + department + 
               ", salary=" + salary + 
               ", performance=" + performance + "]";
    }
}
