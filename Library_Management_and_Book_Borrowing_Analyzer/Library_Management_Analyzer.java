// package Library_Management_and_Book_Borrowing_Analyzer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Library_Management_Analyzer {
    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();

        books.add(new Book(1, "Java Basics", "James", "Programming", 500, 25));
        books.add(new Book(2, "Python Guide", "John", "Programming", 650, 18));
        books.add(new Book(3, "Wings of Fire", "Abdul Kalam", "Biography", 300, 40));
        books.add(new Book(4, "Atomic Habits", "James Clear", "Self Help", 450, 35));
        books.add(new Book(5, "Rich Dad Poor Dad", "Robert", "Finance", 400, 30));
        books.add(new Book(6, "Clean Code", "Robert Martin", "Programming", 750, 22));
        books.add(new Book(7, "The Alchemist", "Paulo", "Fiction", 350, 45));
        books.add(new Book(8, "Think and Grow Rich", "Napoleon", "Finance", 550, 28));
        books.add(new Book(9, "Deep Work", "Cal Newport", "Self Help", 600, 32));
        books.add(new Book(10, "Harry Potter", "J K Rowling", "Fiction", 800, 50));

        
        // 1. Display all book details using ArrayList.
        System.out.println("\nDisplay all book details");
        for (Book bk : books) {
            System.out.println(bk);
        }
        

        // 2. Store book title and price in a HashMap.
        HashMap<String, Integer> titlePrice = new HashMap<>();
        for (Book bk : books) {
            titlePrice.put(bk.title, bk.price);
        }

        System.out.println("\nDisplay book title and price.");
        for (Map.Entry<String, Integer> entry : titlePrice.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        
        
        // 3. Display books whose price is greater than ₹500.
        System.out.println("\nDisplay books whose price is greater than ₹500.");
        for (Book bk : books) {
            if (bk.price > 500) {
                System.out.println(bk);
            }
        }
        
        
        // 4. Calculate the total price of all books.
        int total = 0;
        for (Book bk : books) {
            total += bk.price;
        }
        System.out.println("\nTotal price of all books : " + total);
        
        
        // 5. Find the most expensive book (display title and price).
        int expensive = Integer.MIN_VALUE;
        String expName = "";
        for (Book bk : books) {
            if (bk.price > expensive) {
                expensive = bk.price;
                expName = bk.title;
            }
        }
        System.out.println("\nBook Title : " + expName);
        System.out.println("Expensive Book Price : " + expensive);
        
        
        // 6. Count how many books belong to each category using HashMap.
        HashMap<String, Integer> bookCate = new HashMap<>();
        for (Book bk : books) {
            bookCate.put(bk.category, bookCate.getOrDefault(bk.category, 0) + 1);
        }

        System.out.println("\nBooks belong to each category");
        for (Map.Entry<String, Integer> entry : bookCate.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue()); 
        }
        
        
        // 7. Calculate the average price of books in each category.
        HashMap<String, Integer> totalPrice = new HashMap<>();
        HashMap<String, Integer> bookCount = new HashMap<>();

        for (Book bk : books) {
            
            totalPrice.put(
                bk.category, 
                totalPrice.getOrDefault(bk.category, 0) + bk.price
            );

            bookCount.put(
                bk.category, 
                bookCount.getOrDefault(bk.category, 0) + 1
            );
        }

        System.out.println();
        for (Map.Entry<String, Integer> entry : totalPrice.entrySet()) {
            String category = entry.getKey();
            double avg = (double) entry.getValue() / bookCount.get(category);
            System.out.println(category + " : " + avg);
        }
        
        
        // 8. Find the category with the highest average book price.
        double highestAvgPrice = Double.NEGATIVE_INFINITY;
        String name = "";
        for (Map.Entry<String, Integer> entry : totalPrice.entrySet()) {
            String category = entry.getKey();
            double avg = (double) entry.getValue() / bookCount.get(category);

            if (avg > highestAvgPrice) {
                highestAvgPrice = avg;
                name = entry.getKey();
            }
        }
        System.out.println("\nHighest Average Price Category: " + name);
        System.out.println("Average Price: " + highestAvgPrice);
        
        
        
        // 9. Find all unique authors using HashSet.
        HashSet<String> unique = new HashSet<>();
        for (Book bk : books) {
            unique.add(bk.author);
        }
        System.out.println("\nUnique Authors Name :" + unique);
        
        
        
        // 10. Sort books by borrowCount in descending order and display the top 3 most borrowed books.
        books.sort(new Comparator<Book>() {

            @Override
            public int compare(Book b1, Book b2) {
                return Integer.compare(b2.borrowCount, b1.borrowCount);
            }
        });
        
        System.out.println();
        int count = 0;
        for (Book bk : books) {
            if (count < 3) {
                System.err.println(bk);
                count++;
            }
        }
    }
}
