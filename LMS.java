import java.util.ArrayList;



    abstract class LibraryItem{
        private String itemId;
        private String title;
        private int publicationYear;
        private boolean isAvailable;
        public LibraryItem(String i, String t, int p){
            itemId = i;
            title = t;
            publicationYear = p;
            isAvailable = true;
        }
        public abstract void displayItemDetails(){}
          // Encapsulation (getters)
    public String getItemId() { return itemId; }
    public String getTitle() { return title; }
    public boolean isAvailable() { return isAvailable; }
        public boolean borrowItem() {
        if (isAvailable) {
            isAvailable = false;
            return true;
        }
        return false;
    }
          public boolean returnItem() {
        isAvailable = true;
        return true;
    }
    }

   

    class Book extends LibraryItem{
        private String author;
        private String isbn;
        public Book( String id, String title, int year, String a, String i){
            super(id,title,year);
            author = a;
            isbn = i;
        }
        @Override
        public void displayItemDetails(){
            System.out.println("Book: " + getTitle() +
                ", Author: " + author +
                ", ISBN: " + isbn +
                ", Available: " + isAvailable());
        }
    }


    class Ebook extends Book{
        private String fileFormat;
        private String downloadLink;
        public Ebook( String id, String title, int year, String a, String i,String format,String d){
            super(id, title, year, a, i);
            fileFormat = format;
            downloadLink = d;
        }
        @Override
        
    public boolean borrowItem() {
        System.out.println("Download link provided: " + downloadLink);
        return true; // no availability restriction
    }
    @Override
    public void displayItemDetails() {
        System.out.println("EBook: " + getTitle() +
                ", Format: " + fileFormat +
                ", Available: " + isAvailable());
    }

    }

    class AudioBook extends LibraryItem {
    private String narrator;
    private int durationMinutes;

    public AudioBook(String id, String title, int year, String narrator, int duration) {
        super(id, title, year);
        this.narrator = narrator;
        this.durationMinutes = duration;
    }

    @Override
    public void displayItemDetails() {
        System.out.println("AudioBook: " + getTitle() +
                ", Narrator: " + narrator +
                ", Duration: " + durationMinutes +
                " mins, Available: " + isAvailable());
    }
}


class DVD extends LibraryItem {
    private String director;
    private int runtimeMinutes;

    public DVD(String id, String title, int year, String director, int runtime) {
        super(id, title, year);
        this.director = director;
        this.runtimeMinutes = runtime;
    }

    @Override
    public void displayItemDetails() {
        System.out.println("DVD: " + getTitle() +
                ", Director: " + director +
                ", Runtime: " + runtimeMinutes +
                " mins, Available: " + isAvailable());
    }
}

class Library{
    private LibraryItem[] arr = new LibraryItem[10];
    private int count = 0;

    public void addItem(LibraryItem item){
        arr[count++] = item;
    }

    public LibraryItem findItemById(String id){
        for(int i=0; i < count; i++){
            if(id == arr[i].getItemId()){
                return arr[i];
            }
        }
        return null;
    }
    public void borrow(String itemId){
        LibraryItem item = findItemById(itemId);
        if(item.borrowItem()){
            System.out.println("borrowed successfuly ");
        }else{
            System.out.println("item not Available ");
        }
    }
     public void returnItem(String id) {
        LibraryItem item = findItemById(id);
        if (item != null) {
            item.returnItem();
            System.out.println("Returned successfully");
        }
    }
     public void listAllItems() {
        for (int i = 0; i < count; i++) {
            arr[i].displayItemDetails(); // polymorphism
        }
    }
    
}

public class LMS {
    public static void main(String[] args) {
        Library lms = new Library();
        lib.addItem(new Book("B1", "Java Basics", 2020, "John", "123"));
        lib.addItem(new EBook("E1", "AI Guide", 2022, "Alice", "456", "PDF", "link.com"));
        lib.addItem(new AudioBook("A1", "Learn C", 2019, "David", 120));
        lib.addItem(new DVD("D1", "Inception", 2010, "Nolan", 148));

         System.out.println("\n--- All Items ---");
        lib.listAllItems();

        System.out.println("\n--- Borrow B1 ---");
        lib.borrow("B1");

        System.out.println("\n--- Borrow E1 ---");
        lib.borrow("E1");

        System.out.println("\n--- Return B1 ---");
        lib.returnItem("B1");

        System.out.println("\n--- Final State ---");
        lib.listAllItems();
    }
}

