import java.util.Scanner;

// Class definition
class Student {
    // Member variables
    String name;
    int age;
    String course;

    // Member function to display student details
    void displayDetails() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("Course : " + course);
    }

    // Member function to update course
    void updateCourse(String newCourse) {
        course = newCourse;
        System.out.println("Course updated to: " + course);
    }
}

// Main class
public class ClassObjectDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Creating object of Student class
        Student s1 = new Student();

        // Taking user input
        System.out.print("Enter Student Name: ");
        s1.name = sc.nextLine();

        System.out.print("Enter Age: ");
        s1.age = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Course: ");
        s1.course = sc.nextLine();

        // Display entered details
        s1.displayDetails();

        // Asking user to update course
        System.out.print("\nEnter new course to update: ");
        String newCourse = sc.nextLine();
        s1.updateCourse(newCourse);

        // Display updated details
        s1.displayDetails();

        sc.close();
    }
}

