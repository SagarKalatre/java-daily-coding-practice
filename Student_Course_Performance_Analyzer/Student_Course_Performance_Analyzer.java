// package Student_Course_Performance_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Student_Course_Performance_Analyzer {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(101, "Rahul", "Java", 85, 90));
        students.add(new Student(102, "Amit", "Python", 72, 75));
        students.add(new Student(103, "Priya", "Java", 95, 96));
        students.add(new Student(104, "Sneha", "React", 65, 60));
        students.add(new Student(105, "Karan", "Python", 80, 85));
        students.add(new Student(106, "Neha", "Java", 90, 92));
        students.add(new Student(107, "Rohit", "React", 75, 80));
        students.add(new Student(108, "Pooja", "Python", 88, 95));
        students.add(new Student(109, "Sagar", "Java", 78, 88));
        students.add(new Student(110, "Meera", "React", 92, 98));

        // Part A — Student Analysis
        
        // 1. Display all student details.
        System.out.println("Display all student details.");
        for (Student stud : students) {
            System.out.println(stud);
        }
        
        
        // 2. Store student names and marks in a HashMap.
        HashMap<String, Double> nameMarks = new HashMap<>();
        for (Student stud : students) {
            nameMarks.put(stud.name, stud.marks);
        }

        System.out.println("\nStore student names and marks in a HashMap.");
        for (Map.Entry<String, Double> entry : nameMarks.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
             
        
        // 3. Display students who scored more than 80 marks.
        System.out.println("\nStudent Scorded more then 80%");
        for (Student stud : students) {
            if (stud.marks > 80) {
                System.out.println(stud);
            }
        }
        
        
        // 4. Calculate the total and average marks.
        double totalMarks = 0;
        for (Student stud : students) {
            totalMarks += stud.marks;
        }
        
        double avg = totalMarks / students.size();
        
        System.out.println("\nTotal Marks: " + totalMarks);
        System.out.println("\nAverage Marks: " + avg);
        
        
        // 5. Find the highest-scoring student (name + marks).
        Student topper = students.get(0);
        for (Student stud : students) {
            if (stud.marks > topper.marks) {
                topper = stud;
            }
        }
        System.out.println("Highest Scoring Student: " + topper.name);
        System.out.println("Highest Marks: " + topper.marks);
        
        // double highestMarks = Double.MIN_VALUE;
        // String highestStudent = "";
        // for (Student stud : students) {
        //     if (stud.marks > highestMarks) {
        //         highestMarks = stud.marks;
        //         highestStudent = stud.name;
        //     }
        // }
        // System.out.println("Highest Scoring Student: " + highestStudent);
        // System.out.println("Highest Marks: " + highestMarks);
        
        
        
        // Part B — Course Analysis
        
        // 6. Count students course-wise using HashMap and getOrDefault().
        HashMap<String, Integer> courseWise = new HashMap<>();
        for (Student stud : students) {
            courseWise.put(stud.course, courseWise.getOrDefault(stud.course, 0) + 1);
        }
        
        System.out.println("\nCourse wise Student Count:");
        for (Map.Entry<String, Integer> entry : courseWise.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        
        
        // 7. Calculate average marks course-wise.
        HashMap<String, Integer> courseTotal = new HashMap<>();
        for (Student stud : students) {
            courseTotal.put(
                stud.course, 
                (int) (courseTotal.getOrDefault(stud.course, 0) + stud.marks)
            );
        }

        System.out.println("\nCourse wise Average Marks Count:");
        double courseAvg = 0;
        for (Map.Entry<String, Integer> entry : courseTotal.entrySet()) {
            String courseName = entry.getKey();
            double totalMark = entry.getValue();
            double studentCount = courseWise.get(entry.getKey());
            courseAvg = totalMark / studentCount;
            System.out.println(courseName + " : " + courseAvg);
        }
        
        
        
        // 8. Find the course with the highest average marks.
        double highestCourseAvgMarks = Double.NEGATIVE_INFINITY;
        String courseName = "";
        for (Map.Entry<String, Integer> entry : courseTotal.entrySet()) {
            double total = entry.getValue();
            String name = entry.getKey();
            double count = courseWise.get(entry.getKey());
            double CourseAvg = total / count;

            if (CourseAvg > highestCourseAvgMarks) {
                highestCourseAvgMarks = CourseAvg;
                courseName = name;
            }
        }
        System.out.println("\nCourse with Highest Average Marks:");
        System.out.println("Course Name   : " + courseName);
        System.out.println("Average Marks : " + highestCourseAvgMarks);
        
        
        
        // 9. Find unique marks using HashSet and count them.
        HashSet<Double> unique = new HashSet<>();
        
        for (Student stud : students) {
            unique.add(stud.marks);
        }
        
        System.out.println("\nUnique Marks: " + unique);
        System.out.println("Total Unique Marks: " + unique.size());
        
        
        // 10. Sort students by marks in descending order using Comparator and display the top 3.
        students.sort(new Comparator<Student>() {

            @Override
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.marks, s1.marks);
            }
            
        });
        
        System.out.println("\nTop 3 Student Based on Marks.");
        int count = 0;
        for (Student stud : students) {
            if (count == 3) {
                break;
            }
            System.out.println(stud);
            count++;
        }


    }
}
