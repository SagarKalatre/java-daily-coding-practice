// package Student_Course_Marks_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;


public class Student_Course_Marks_Analyzer {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(101, "Rahul", "Java", 85));
        students.add(new Student(102, "Amit", "Python", 72));
        students.add(new Student(103, "Priya", "Java", 95));
        students.add(new Student(104, "Sneha", "React", 65));
        students.add(new Student(105, "Karan", "Python", 80));
        students.add(new Student(106, "Neha", "Java", 90));
        students.add(new Student(107, "Rohit", "React", 75));
        students.add(new Student(108, "Pooja", "Python", 88));

        // System.out.println(students);

        // 1	Display all student details.	ArrayList
        System.out.println("\nDisplay all student details.");
        for (Student stud : students) {
            System.out.println(stud);
        }
    

        
        // 2	Store student names and marks in HashMap.	HashMap
        HashMap<String, Integer> nameMarks = new HashMap<>();
        for (Student stud : students) {
            nameMarks.put(stud.name, stud.marks);
        }

        System.out.println("\nStore student names and marks in HashMap");
        for (var stud : nameMarks.entrySet()) {
            System.out.println(stud.getKey() + " : " + stud.getValue());
        }
    


        // 3	Display students scoring above 80.	Filtering
        System.out.println("\nDisplay students scoring above 80.");
        for (Student stud : students) {
            if (stud.marks > 80) {
                System.out.println(stud);
            }
        }
    
    

        // 4	Calculate average marks of all students.	Calculation
        double total = 0;
        for (Student stud : students) {
            total += stud.marks;
        }

        double avg = total / students.size();
        System.out.println("\nAverage Marks : " + avg);

    

        // 5	Find highest-scoring student.	Loop
        int highest = Integer.MIN_VALUE;
        String name = "";
        
        for (Student stud : students) {
            if (stud.marks > highest) {
                highest = stud.marks;
                name = stud.name;
            }
        }
        System.err.println("\nHighest scoring student : " + name + ", Marks : " + highest);
    


        // 6	Count students course-wise.	HashMap + getOrDefault
        HashMap<String, Integer> course_wise = new HashMap<>();
        
        for (Student stud : students) {
            course_wise.put(stud.course, course_wise.getOrDefault(stud.course, 0) + 1);
        }

        for (Map.Entry<String, Integer> cour : course_wise.entrySet()) {
            System.out.println("Course: " + cour.getKey() + " Students: " + cour.getValue());
        }
    

        // 7	Find unique marks using HashSet.	HashSet
        HashSet<Integer> unique = new HashSet<>();

        for (Student stud : students) {
            unique.add(stud.marks);
        }
        System.out.println("\nUnique Marks: " + unique);
        // System.out.println("Total Unique Marks: " + unique.size());


    
        // 8	Sort students by marks in ascending order.	Comparator
        students.sort(new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Integer.compare(s1.marks, s2.marks);
            }
        });
        System.out.println("\nStudents Sorted by marks in ascending order");
        for (Student stud : students) {
            System.out.println(stud);
        }
    } 
}
