import java.util.*;

public class contactApp {

    static class contacts {
        String Name;
        String Phone;
        String email;

        public contacts(String n, String p, String e) {
            Name = n;
            Phone = p;
            email = e;
        }

        public void display() {
            System.out.println("Name: " + Name + ", Phone: " + Phone + ", Email: " + email);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<contacts> arr = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Contact Book ---");
            System.out.println("1. Add Contact");
            System.out.println("2. Remove Contact");
            System.out.println("3. Search Contact");
            System.out.println("4. Display All Contacts");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                // ➕ ADD CONTACT
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    if (exists(name, arr)) {
                        System.out.println("Duplicate contact! Not added.");
                        break;
                    }

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    arr.add(new contacts(name, phone, email));
                    System.out.println("Contact added successfully.");
                    break;

                // ❌ REMOVE
                case 2:
                    System.out.print("Enter Name to remove: ");
                    String removeName = sc.nextLine();

                    if (remove(removeName, arr)) {
                        System.out.println("Removed successfully.");
                    } else {
                        System.out.println("Contact not found.");
                    }
                    break;

                // 🔍 SEARCH
                case 3:
                    System.out.print("Enter Name to search: ");
                    String searchName = sc.nextLine();
                    search(searchName, arr);
                    break;

                // 📋 DISPLAY
                case 4:
                    displayAll(arr);
                    break;

                // 🚪 EXIT
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // 🔁 CHECK DUPLICATE
    public static boolean exists(String name, ArrayList<contacts> arr) {
        for (contacts c : arr) {
            if (c.Name.equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    // ❌ REMOVE
    public static boolean remove(String name, ArrayList<contacts> arr) {
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i).Name.equalsIgnoreCase(name)) {
                arr.remove(i);
                return true;
            }
        }
        return false;
    }

    // 🔍 SEARCH
    public static void search(String name, ArrayList<contacts> arr) {
        for (contacts c : arr) {
            if (c.Name.equalsIgnoreCase(name)) {
                c.display();
                return;
            }
        }
        System.out.println("Contact not found.");
    }

    // 📋 DISPLAY ALL
    public static void displayAll(ArrayList<contacts> arr) {
        if (arr.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        System.out.println("\n--- Contact List ---");
        for (contacts c : arr) {
            c.display();
        }
    }
}