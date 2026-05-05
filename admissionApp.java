import java.util.*;

// Custom Exceptions
class InvalidNameException extends Exception {
    public InvalidNameException(String msg) {
        super(msg);
    }
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

class InvalidEmailException extends Exception {
    public InvalidEmailException(String msg) {
        super(msg);
    }
}

class InvalidMarksException extends Exception {
    public InvalidMarksException(String msg) {
        super(msg);
    }
}

class AdmissionNotAllowedException extends Exception {
    public AdmissionNotAllowedException(String msg) {
        super(msg);
    }
}

// Student Class
class Student {
    String name;
    int age;
    String email;
    int marks;

    public Student(String name, int age, String email, int marks)
            throws InvalidNameException, InvalidAgeException,
                   InvalidEmailException, InvalidMarksException,
                   AdmissionNotAllowedException {

        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException("Name cannot be empty");
        }

        if (age < 17 || age > 25) {
            throw new InvalidAgeException("Age must be between 17 and 25");
        }

        if (!email.contains("@") || !email.contains(".")) {
            throw new InvalidEmailException("Invalid email format");
        }

        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100");
        }

        if (marks < 60) {
            throw new AdmissionNotAllowedException("Marks < 60, admission denied");
        }

        this.name = name;
        this.age = age;
        this.email = email;
        this.marks = marks;
    }

    public void display() {
        System.out.println("Name: " + name + ", Age: " + age +
                ", Email: " + email + ", Marks: " + marks);
    }
}

// Main Class
public class admissionApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            try {
                System.out.println("\nEnter details of student " + (i + 1));

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Marks: ");
                int marks = sc.nextInt();
                sc.nextLine();

                Student s = new Student(name, age, email, marks);
                list.add(s);

                System.out.println("Admission Successful!");

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                i--; // retry same student
            }
        }

        System.out.println("\n--- Valid Students ---");
        for (Student s : list) {
            s.display();
        }

        sc.close();
    }
}