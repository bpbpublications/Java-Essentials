// Parent class
class Person {
    void displayInfo() {
        System.out.println("I am a person.");
    }
}

// Child class 1
class Teacher extends Person {
    void teach() {
        System.out.println("I am teaching a class.");
    }
}

// Child class 2
class Student extends Person {
    void study() {
        System.out.println("I am studying Java.");
    }
}

// Main class
public class Hierarchical {
    public static void main(String[] args) {
        Teacher t = new Teacher();
        System.out.println("--- Teacher Object ---");
        t.displayInfo();  // inherited from Person
        t.teach();        // Teacher's own method

        System.out.println();

        Student s = new Student();
        System.out.println("--- Student Object ---");
        s.displayInfo();  // inherited from Person
        s.study();        // Student's own method
    }
}