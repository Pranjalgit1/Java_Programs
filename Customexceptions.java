import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

class InvalidNameException extends Exception {
    public InvalidNameException(String msg) { super(msg); //without this call e.getMessage() would return null 😐}
    }
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) { super(msg); }
}

class InvalidEmailException extends Exception {
    public InvalidEmailException(String msg) { super(msg); }
}

class InvalidMarksException extends Exception {
    public InvalidMarksException(String msg) { super(msg); }
}

class NotEligibleException extends Exception {
    public NotEligibleException(String msg) { super(msg); }
}
class Student {
    String name;
    int age;
    String email;
    double marks;

    public Student(String name, int age, String email, double marks)
            throws InvalidNameException, InvalidAgeException,
                   InvalidEmailException, InvalidMarksException,
                   NotEligibleException {

        // Name
        if (name == null || name.trim().isEmpty())
            throw new InvalidNameException("Name cannot be empty.");

        // Age
        if (age < 17 || age > 25)
            throw new InvalidAgeException("Age must be between 17 and 25.");

        // Email (simple domain check)
        if (!isValidEmail(email))
            throw new InvalidEmailException("Email must contain '@' and a valid domain.");

        // Marks range
        if (marks < 0 || marks > 100)
            throw new InvalidMarksException("Marks must be between 0 and 100.");

        // Eligibility
        if (marks < 60)
            throw new NotEligibleException("Marks < 60. Not eligible for admission.");

        this.name = name.trim();
        this.age = age;
        this.email = email.trim();
        this.marks = marks;
    }
        private boolean isValidEmail(String email) {
                if (email == null) return false;
                email = email.toLowerCase().trim();
                // Simple domain rule for exams
                return email.contains("@") &&
                    (email.endsWith(".com") || email.endsWith(".in") || email.endsWith(".edu"));
            }

            public void display() {
                System.out.println("Name: " + name +
                        ", Age: " + age +
                        ", Email: " + email +
                        ", Marks: " + marks);
            }
}
public class Customexceptions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

         System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline
        int i =0 ;
        while(i < n){
            try{
                System.out.println("\n--- Enter details for Student " + (i + 1) + " ---");

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Marks: ");
                double marks = sc.nextDouble();
                sc.nextLine();

                Student s = new Student(name, age, email, marks);
                list.add(s);

                System.out.println("✔ Admission successful!");
                i++; // move to next only if valid
            }catch(InvalidNameException |
                     InvalidAgeException |
                     InvalidEmailException |
                     InvalidMarksException |
                     NotEligibleException e){
                    System.out.println("❌ Error: " + e.getMessage());
                System.out.println("↺ Please re-enter this student's details.");
                
            }
        }
         // 📋 Display all valid entries
        System.out.println("\n=== Admitted Students ===");
        for (Student s : list) {
            s.display();
        }

        sc.close();
    }
    }

