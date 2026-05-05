import java.util.HashSet;
import java.util.Scanner;

public class hashSet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // HashSet to store unique product codes
        HashSet<String> productCodes = new HashSet<>();

        while (true) {
            
            System.out.println("\n--- Product Code Management System ---");
            System.out.println("1. Add Product Code");
            System.out.println("2. Check Product Code Exists");
            System.out.println("3. Display Total Unique Product Codes");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");


            int choice = sc.nextInt();
            sc.nextLine();// consume newline
            switch (choice) {
                case 1:
                        System.out.print("Enter product code : ");
                        String code = sc.nextLine().toLowerCase();

                        if(productCodes.add(code)) System.out.println("Code added successfully ");
                        else{
                            System.out.println("Adding failed duplicate product");
                        }
                        break;
                
                case 2:
                        System.out.println("Enter code to check : ");
                        String checker = sc.nextLine().toLowerCase();
                        
                        if(productCodes.contains(checker)){
                            System.out.println("product exists ");
                        }else{
                            System.out.println("Product doesn't exists ");
                        }
                        break;
                case 3:
                        System.out.println("Displying all products");
                        for(String s : productCodes){
                            System.out.println(s);
                        }
                        System.out.println("size : " + productCodes.size()  );
                        break;
                case 4:
                        System.out.println("Exiting system...");
                        sc.close();
                        return;
                default:
                    System.out.println("invalid choice try again.");
            }
        }
    }
}
