class Student {
    String name;
    int age;

    // Default constructor (no parameters)
    Student() {
        name = "Unknown";
        age = 0;
    }

    // Parameterized constructor (with parameters)
    Student(String n, int a) {
        name = n;
        age = a;
    }

    // Method to display student details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Test {
    public static void main(String[] args) {
        // Creating object using default constructor
        Student s1 = new Student();

        // Creating object using parameterized constructor
        Student s2 = new Student("Alex", 20);

        // Displaying data
        System.out.println("Student 1 Details:");
        s1.display();

        System.out.println("\nStudent 2 Details:");
        s2.display();
    }
}
