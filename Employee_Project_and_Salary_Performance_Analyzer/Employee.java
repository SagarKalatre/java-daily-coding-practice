// package Employee_Project_and_Salary_Performance_Analyzer;

public class Employee {
    int id;
    String name;
    String department;
    double salary;
    int projectsCompleted;

    
    public Employee(int id, String name, String department, double salary, int projectsCompleted) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.projectsCompleted = projectsCompleted;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + department
                + " " + salary + " " + projectsCompleted;
    }
}
