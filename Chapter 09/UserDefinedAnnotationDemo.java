// Creating a user-defined annotation
@interface Author {
    String name();
}

// Applying the annotation
@Author(name = "Naresh Purohit")
class JavaBook {
    void display() {
        System.out.println("Welcome to Java Annotations.");
    }
}

public class UserDefinedAnnotationDemo {
    public static void main(String[] args) {
        JavaBook obj = new JavaBook();
        obj.display();
    }
}