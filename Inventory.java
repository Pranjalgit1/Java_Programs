import java.util.ArrayList;
import java.util.Scanner;

// Abstract Base Class
/*Topics Covered: Abstract Class and Methods, Inheritance, 
Polymorphism (Overriding), Encapsulation, Constructors, Array of 
Objects. 
Develop an inventory management system for different types of products. 
1. Product Abstract Class: 
• Attributes: productId (String), name (String), price (double), 
quantityInStock (int). 
• Constructor to initialize common attributes. 
• Abstract method: calculateValue() (returns double - abstract 
because calculation differs per product type). 
• Concrete methods: updateStock(int change) (adjusts 
quantityInStock), displayProductDetails(). 

2. Concrete Product Classes (Electronics, Book, FoodItem): 
• Extend Product. 
• Electronics: Additional attributes: warrantyMonths (int). 
Implement calculateValue(): price * quantityInStock * (1 + 
warrantyMonths/120.0) (simple bonus for warranty). 
• Book: Additional attributes: author (String), isbn (String). 
Implement calculateValue(): price * quantityInStock. 
• FoodItem: Additional attributes: expirationDate (String - 
simplified, e.g., "YYYY-MM-DD"). Implement calculateValue(): 
price * quantityInStock * (isExpired() ? 0.5 : 1.0) (halve value if 
expired). 
• Provide constructors and override displayProductDetails() to 
include specific attributes.
    3. Inventory Class (or Main Method): 
• Maintain an Array of Objects of type Product. 
• Implement methods to: 
o addProduct(Product p): Add a product. 
o removeProduct(String productId): Remove a 
product. 
o getTotalInventoryValue(): Iterate through the 
Product array, call calculateValue() polymorphically 
for each product, and sum the results. 
o listAllProducts(): Display details of all products. 
• Demonstrate adding various product types, updating stock, and 
calculating total inventory value. 
 */

class InvalidProductID extends Exception{
    public InvalidProductID(String msg){
        super(msg);
    }
}
class InvalidExpiry extends Exception{
    public InvalidExpiry(String msg){
        super(msg);
    }
}
abstract class Product {
    protected String productId;
    protected String name;
    protected double price;
    protected int quantityInStock;

    private static int counter = 100; 
    public static String generateId(){
        return "P" + counter++;
    }

    Product(String pid, String n, double p, int qty) throws InvalidProductID {
         if (pid == null) {
            pid = generateId(); // auto-generate if null
        }
        if (!pid.matches("P\\d{3}")) {
             throw new InvalidProductID("Invalid Product ID: " + pid);
        }
        productId = pid; //dont want to pass null then do this.productId = generateId();
        name = n;
        price = p;
        quantityInStock = qty;
    }

    abstract double calculateValue();

    int updateStock(int qty) {
        if (qty > 0) {
            this.quantityInStock += qty;
        }
        return this.quantityInStock;
    }

    void displayProductDetails() {
        System.out.println("ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantityInStock);
    }
}

// Electronics Class
class Electronics extends Product  throws InvalidProductID{
    private int warrantyMonths;

    Electronics(String id, String name, double price, int stock, int warranty) {
        super(id, name, price, stock); // fixed
        this.warrantyMonths = warranty;
    }

    @Override
    double calculateValue() {
        return price * quantityInStock * (1 + warrantyMonths / 120.0);
    }

    @Override
    void displayProductDetails() {
        super.displayProductDetails();
        System.out.println("Type: Electronics | Warranty: " + warrantyMonths + " months");
    }
}

// Book Class
class Book extends Product throws InvalidProductID{
    private String author;
    private String isbn;

    Book(String id, String name, double price, int stock, String author, String isbn) {
        super(id, name, price, stock);
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    double calculateValue() {
        return price * quantityInStock;
    }

    @Override
    void displayProductDetails() {
        super.displayProductDetails();
        System.out.println("Type: Book | Author: " + author + " | ISBN: " + isbn);
    }
}

// FoodItem Class
class FoodItem extends Product {
    private String expirationDate;

    FoodItem(String id, String name, double price, int stock, String expDate) throws InvalidProductID, InvalidExpiry {
        if(!expDate.matches("\\d{4}-\\d{2}-\\d{2}")){
            throw new InvalidExpiry("Invalid expiry date " + expDate);
        }
        super(id, name, price, stock);
        this.expirationDate = expDate;
    }

   private boolean isExpired() {
    return expirationDate.compareTo("2026-01-01") < 0;
}

    @Override
    double calculateValue() {
        return isExpired() ? (price * quantityInStock * 0.5)
                           : (price * quantityInStock);
    }

    @Override
    void displayProductDetails() {
        super.displayProductDetails();
        System.out.println("Type: Food | Expiration: " + expirationDate);
    }
}

// Inventory Class
class Inventory {
    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public void removeProduct(String productId) {
        products.removeIf(p -> p.productId.equalsIgnoreCase(productId));
    }

    public double getTotalInventoryValue() {
        double total = 0;
        for (Product p : products) {
            total += p.calculateValue();
        }
        return total;
    }

    public void listAllProducts() {
        for (Product p : products) {
            p.displayProductDetails();
            System.out.println("----------------------");
        }
    }

    public Product findProductById(String productId) {
        for (Product p : products) {
            if (p.productId.equalsIgnoreCase(productId)) {
                return p;
            }
        }
        return null;
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        Inventory myInv = new Inventory();

        // Adding products
        try{
                new Electronics(null, "Mobile", 39999, 5, 24);
                new Book(null, "Java Guide", 500, 10, "XYZ", "123");
                new FoodItem(null, "Pizza", 250, 9, "2026-04-01");
        }catch (InvalidProductID e) {
            System.out.println("Product ID Error: " + e.getMessage());
        } catch (InvalidExpiry e) {
            System.out.println("Expiry Error: " + e.getMessage());
        } catch (Exception e) {   // catches EVERYTHING else
            System.out.println("General Error: " + e.getMessage());
}
     

        System.out.println("Current Inventory:");
        myInv.listAllProducts();

        System.out.println("Total Inventory Value: " + myInv.getTotalInventoryValue());

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product ID to update stock: ");
        String id = sc.nextLine();

        Product foundProduct = myInv.findProductById(id);

        if (foundProduct != null) {
            System.out.print("Enter quantity to add: ");
            int change = sc.nextInt();
            foundProduct.updateStock(change);

            System.out.println("Updated Product Details:");
            foundProduct.displayProductDetails();
        } else {
            System.out.println("Product not found!");
        }

        sc.close();
    }
}