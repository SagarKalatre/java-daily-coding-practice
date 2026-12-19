// package Employee_Project_and_Department_Revenue_Analyzer;

public class Employee {
    int id;
    String name;
    String department;
    String project;
    int salary;
    int performance;

    public Employee(int id, String name, String department, String project, int salary, int performance) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.project = project;
        this.salary = salary;
        this.performance = performance;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", project=" + project
                + ", salary=" + salary + ", performance=" + performance + "]";
    }
}