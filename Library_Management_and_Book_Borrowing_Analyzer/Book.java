// package Library_Management_and_Book_Borrowing_Analyzer;

public class Book {
    int id;
    String title;
    String author;
    String category;
    int price;
    int borrowCount;

    public Book(int id, String title, String author, String category, int price, int borrowCount) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
        this.borrowCount = borrowCount;
    }

    @Override
    public String toString() {
        return "Book [id=" + id + ", title=" + title + ", author=" + author + ", category=" + category + ", price="
                + price + ", borrowCount=" + borrowCount + "]";
    }
}
