import java.util.*;

// ===================== Custom Exceptions =====================
class InvalidReturnException extends Exception {
    public InvalidReturnException(String msg) {
        super(msg);
    }
}

class OverdueException extends Exception {
    public OverdueException(String msg) {
        super(msg);
    }
}

// ===================== Interface =====================
interface LibraryItem {

    void borrowItem();
    void returnItem() throws InvalidReturnException, OverdueException;
    double calculateLateFee();

    // Default method
    default void updateItemTitle(BaseItem item, String newTitle) {
        item.title = newTitle;
    }

    // Default method
    default void printItemDetails(BaseItem item) {
        System.out.println("\nID: " + item.itemId);
        System.out.println("Title: " + item.title);
        System.out.println("Borrowed: " + item.borrowed);
        System.out.println("Due Day: " + item.dueDate);
    }

    // Static method
    static boolean isValidItemId(String itemId) {
        return itemId.matches("ITEM\\d{4}");
    }
}

// ===================== Abstract Class =====================
abstract class BaseItem implements LibraryItem {
    String itemId;
    String title;
    boolean borrowed;
    int dueDate;

    static final int TODAY = 10; // assume current day

    public BaseItem(String itemId, String title) {
        if (!LibraryItem.isValidItemId(itemId)) {
            throw new IllegalArgumentException("Invalid ID");
        }
        this.itemId = itemId;
        this.title = title;
        this.borrowed = false;
    }
}

// ===================== Book =====================
class Book extends BaseItem {

    public Book(String id, String title) {
        super(id, title);
    }

    public void borrowItem() {
        borrowed = true;
        dueDate = TODAY + 7;
        System.out.println("Book borrowed");
    }

    public void returnItem() throws InvalidReturnException, OverdueException {
        if (!borrowed) {
            throw new InvalidReturnException("Not borrowed");
        }

        if (TODAY > dueDate) {
            throw new OverdueException("Late Fee: " + calculateLateFee());
        }

        borrowed = false;
        System.out.println("Book returned");
    }

    public double calculateLateFee() {
        if (TODAY > dueDate) {
            return (TODAY - dueDate) * 5;
        }
        return 0;
    }
}

// ===================== Magazine =====================
class Magazine extends BaseItem {

    public Magazine(String id, String title) {
        super(id, title);
    }

    public void borrowItem() {
        borrowed = true;
        dueDate = TODAY + 3;
        System.out.println("Magazine borrowed");
    }

    public void returnItem() throws InvalidReturnException {
        if (!borrowed) {
            throw new InvalidReturnException("Not borrowed");
        }

        borrowed = false;
        System.out.println("Magazine returned");
    }

    public double calculateLateFee() {
        return 0;
    }
}

// ===================== EBook =====================
class EBook extends BaseItem {

    public EBook(String id, String title) {
        super(id, title);
    }

    public void borrowItem() {
        borrowed = true;
        dueDate = TODAY + 10;
        System.out.println("EBook borrowed");
    }

    public void returnItem() {
        borrowed = false;
        System.out.println("EBook returned");
    }

    public double calculateLateFee() {
        return 0;
    }
}

// ===================== Main =====================
public class LibraryApp {
    public static void main(String[] args) {

        Book b = new Book("ITEM1234", "Java");
        Magazine m = new Magazine("ITEM5678", "Tech");
        EBook e = new EBook("ITEM9999", "AI");

        b.borrowItem();
        m.borrowItem();
        e.borrowItem();

        try {
            b.returnItem();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

        try {
            m.returnItem();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

        e.returnItem();

        b.updateItemTitle(b, "Advanced Java");

        b.printItemDetails(b);
        m.printItemDetails(m);
        e.printItemDetails(e);
    }
}