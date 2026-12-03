import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class Student_Course_Performance_Analyzer {
    public static void main(String[] args) {
        ArrayList<String> courses = new ArrayList<>(
                Arrays.asList("Java", "Python", "SQL", "React"));


        // Display all course names.
        System.out.println(courses);



        // Store student marks course-wise using nested HashMap.
        HashMap<String, HashMap<String, Integer>> studentMarks = new HashMap<>();
        for (String cour : courses) {
            studentMarks.put(cour, new HashMap<>());
        }

        // Java students
        studentMarks.get("Java").put("Sagar", 85);
        studentMarks.get("Java").put("Rahul", 72);
        studentMarks.get("Java").put("Priya", 95);
        studentMarks.get("Java").put("Amit", 65);
        studentMarks.get("Java").put("Sneha", 88);

        // Python students
        studentMarks.get("Python").put("Omkar", 78);
        studentMarks.get("Python").put("Vishal", 90);
        studentMarks.get("Python").put("Jeevan", 68);
        studentMarks.get("Python").put("Neha", 84);

        // SQL students
        studentMarks.get("SQL").put("Rohan", 92);
        studentMarks.get("SQL").put("Pooja", 75);
        studentMarks.get("SQL").put("Karan", 81);

        // React students
        studentMarks.get("React").put("Anjali", 89);
        studentMarks.get("React").put("Akash", 70);
        studentMarks.get("React").put("Meera", 96);
        studentMarks.get("React").put("Varun", 77);
        studentMarks.get("React").put("Isha", 83);



        // Display all courses with their students and marks.
        for (String cour : courses) {
            System.out.println(cour + " : " + studentMarks.get(cour));
        }



        // Display students who scored more than 80 in each course.
        for (String cour : courses) {
            HashMap<String, Integer> course = studentMarks.get(cour);

            if (course != null) {
                for (var score : course.entrySet()) {
                    if (score.getValue() > 80) {
                        System.out.println(cour + " -> " + score.getKey() + " : " + score.getValue());
                    }
                }
            }
        }



        // Calculate the total marks for each course.
        for (String cour : courses) {
            double total = 0;
            HashMap<String, Integer> course = studentMarks.get(cour);

            // for (int marks : course.values()) {
            //     total += marks;
            // }
            // System.out.println(cour + " Total Marks is : " + total);

            if (course != null) {
                for (int marks : course.values()) {
                    total += marks;
                }
                System.out.println(cour + " Total Marks is : " + total);
            }
        }



        // Calculate the average marks for each course.
        for (String cour : courses) {
            double total = 0;
            double count = 0;
            HashMap<String, Integer> course = studentMarks.get(cour);

            if (course != null) {
                for (int marks : course.values()) {
                    total += marks;
                    count++;
                }
            }
            double avg = total / count;
            System.out.println(avg);
        }

        // double total = 0;
        // int count = 0;
        // for (String cour : courses) {
        //     HashMap<String, Integer> course = studentMarks.get(cour);

        //     if (course != null) {
        //         for (int marks : course.values()) {
        //             total += marks;
        //             count++;
        //         }
        //     }
        // }
        // double avg = total / count;
        // System.out.println(avg);




        // Find the highest-scoring student in each course.
        for (String cour : courses) {
            int highestScore = Integer.MIN_VALUE;
            String name = "";
            HashMap<String, Integer> course = studentMarks.get(cour);

            if (course != null) {
                for (var co : course.entrySet()) {
                    if (co.getValue() > highestScore) {
                        highestScore = co.getValue();
                        name = co.getKey();
                    }
                }
            }
            System.out.println(cour + " Highest-scoring student are " + name + " : " +highestScore);
        }

        

        // Search for a student named "Rahul" across all courses.
        String searchName = "Rahul";
        boolean found = false;
        for (String cour : courses) {
            HashMap<String, Integer> course = studentMarks.get(cour);

            // if (course != null && course.containsKey(searchName)) {
            //     System.out.println(searchName + " found in " + cour + " with marks: " + course.get(searchName));
            //     found = true;
            // }
            if (course != null) {
                for (var co : course.entrySet()) {
                    if (co.getKey().equals(searchName)) {
                        System.out.println(searchName + " found in " + cour + " with marks: " + co.getValue());
                        found = true;
                        break;
                    }
                }
            }
        }
        if (!found) {
            System.out.println("Student Not Found....!");
        }



        // Find all unique marks using HashSet and display their count.
        HashSet<Integer> unique = new HashSet<>();
        for (String cour : courses) {
            HashMap<String, Integer> course = studentMarks.get(cour);
            unique.addAll(course.values());
        }
        System.out.println("Unique Marks are : " + unique);
        System.out.println("Total Unique Marks are : " + unique.size());



        // Find the course with the highest average marks.
        double highestAvg = Double.MIN_VALUE;
        String highestCour = "";
        for (String cour : courses) {
            HashMap<String, Integer> course = studentMarks.get(cour);

            double total = 0;
            if (course != null) {
                for (int marks : course.values()) {
                    total += marks;
                }
                
                double avgMarks = total / course.size();
                if (avgMarks > highestAvg) {
                    highestAvg = avgMarks;
                    highestCour = cour;
                }
            }
        }
        if (!highestCour.isEmpty()) {
            System.out.println("Course With Highest Average : " + highestCour + " : " + highestAvg);
        } else {
            System.out.println("No Course Data Available...!");
        }
    }
}
