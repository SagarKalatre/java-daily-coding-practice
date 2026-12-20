// package Student_Examination_and_Course_Performance_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

import javax.print.DocFlavor.INPUT_STREAM;

public class Student_Examination_Analyzer {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1, "Rahul", "Java", "IT", 85, 90));
        students.add(new Student(2, "Amit", "Python", "IT", 72, 80));
        students.add(new Student(3, "Priya", "Java", "IT", 95, 95));
        students.add(new Student(4, "Sneha", "React", "CS", 65, 75));
        students.add(new Student(5, "Karan", "Python", "CS", 80, 85));
        students.add(new Student(6, "Neha", "Java", "IT", 90, 98));
        students.add(new Student(7, "Rohit", "React", "CS", 75, 82));
        students.add(new Student(8, "Pooja", "Python", "CS", 88, 92));
        students.add(new Student(9, "Sagar", "Java", "IT", 78, 88));
        students.add(new Student(10, "Meera", "React", "CS", 92, 96));


        // 1. Display all student details using ArrayList.
        System.out.println("\nDisplay all student details.");
        for (Student stud : students) {
            System.out.println(stud);
        }
        
        // 2. Store student name and marks in a HashMap.
        HashMap<String, Integer> nameMarks = new HashMap<>();
        for (Student stud : students) {
            nameMarks.put(stud.name, stud.marks);
        }

        System.out.println("\nStore student name and marks");
        for (Map.Entry<String, Integer> entry : nameMarks.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 3. Display students who scored more than 80 marks.
        System.out.println("\nDisplay students who scored more than 80 marks.");
        for (Student stud : students) {
            if (stud.marks > 80) {
                System.out.println(stud);
            }
        }
        
        // 4. Calculate total marks and average marks of all students.
        int totalMarks = 0;
        for (Student stud : students) {
            totalMarks += stud.marks;
        }
        System.out.println("\nTotal Marks : " + totalMarks);
        double avgMarks = (double) totalMarks / students.size();
        System.out.println("\nAverage Marks : " + avgMarks);

        
        // 5. Find the student with the highest marks. Display name and marks.
        int highestMarks = Integer.MIN_VALUE;
        String highestName = "";
        for (Student stud : students) {
            if (stud.marks > highestMarks) {
                highestMarks = stud.marks;
                highestName = stud.name;
            }
        }
        System.out.println("\nHighest Scoring Student : " + highestName + " (" + highestMarks + ").");
        
        // 6. Count students in each course using HashMap.
        HashMap<String, Integer> courseCount = new HashMap<>();
        for (Student stud : students) {
            courseCount.put(stud.course, courseCount.getOrDefault(stud.course, 0) + 1);
        }

        System.out.println("\nCount students in each course");
        for (Map.Entry<String, Integer> entry : courseCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        // 7. Calculate average marks for each course.
        HashMap<String, Integer> marksCount = new HashMap<>();
        for (Student stud : students) {
            marksCount.put(stud.course, marksCount.getOrDefault(stud.course, 0) + stud.marks);
        }

        System.out.println("\nCalculate average marks for each course.");
        for (Map.Entry<String, Integer> entry : courseCount.entrySet()) {
            double avgCourse = (double) marksCount.get(entry.getKey()) / entry.getValue();
            
            System.out.println(entry.getKey() + " : " + avgCourse + " Marks");
        }
        
        // 8. Find the course with the highest average marks.
        double highestAvgCourse = Integer.MIN_VALUE;
        String higtestAvgName = "";
        for (Map.Entry<String, Integer> entry : courseCount.entrySet()) { 
            double avgHigtCo = (double) marksCount.get(entry.getKey()) / entry.getValue();

            if (avgHigtCo > highestAvgCourse) {
                highestAvgCourse = avgHigtCo;
                higtestAvgName = entry.getKey();
            }
        }
        System.out.println("\n" + higtestAvgName + " with the highest average marks " + highestAvgCourse);
        
        // 9. Find all unique attendance values using HashSet and display their count.
        HashSet<Integer> unique = new HashSet<>();
        for (Student stud : students) {
            unique.add(stud.attendance);
        }
        System.out.println("\nUnique attendance values : " + unique);
        System.out.println("Unique attendance Count : " + unique.size());
        
        // 10. Sort students by marks in descending order and display the top 3 students.
        students.sort(new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Integer.compare(s2.marks, s1.marks);
            }
        });

        System.out.println("\nTop 3 Students Based on Marks:");
        int count = 0;

        for (Student stud : students) {
            if (count < 3) {
                System.out.println(stud);
                count++;
            }
        }
    
    
    
    }
}
