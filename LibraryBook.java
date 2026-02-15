package LabTasks04;

public class LibraryBook{
    String bookTitle;
    double price;

    LibraryBook(){
        bookTitle = "Unknown";
        price = 0;
    }

    LibraryBook(String title){
        this.bookTitle = title;
        this.price = 500.0;
    }

    LibraryBook(String title, double bookPrice){
        this.bookTitle = title;
        this.price = bookPrice;
    }

    void display() {
        System.out.println("Title: " + bookTitle + ", Price: " + price);
    }
    
    public static void main(String[] args){
        LibraryBook book1 = new LibraryBook();
        LibraryBook book2 = new LibraryBook("Flow: The Psychology of Optimal Experience");
        LibraryBook book3 = new LibraryBook("Atomic Habits", 1500.0);
        book1.display();
        book2.display();
        book3.display();
        
    }
}
