// package Student_Examination_and_Course_Performance_Analyzer;

public class Student {
    int id;
    String name;
    String course;
    String department;
    int marks;
    int attendance;

    public Student(int id, String name, String course, String department, int marks, int attendance) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.department = department;
        this.marks = marks;
        this.attendance = attendance;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", course=" + course + ", department=" + department + ", marks="
                + marks + ", attendance=" + attendance + "]";
    }
}
