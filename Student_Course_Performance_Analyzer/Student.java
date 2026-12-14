// package Student_Course_Performance_Analyzer;

public class Student {
    int id;
    String name;
    String course;
    double marks;
    double attendance;

    public Student(int id, String name, String course, double marks, double attendance) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
        this.attendance = attendance;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", course=" + course + ", marks=" + marks + ", attendance="
                + attendance + "]";
    }
}
