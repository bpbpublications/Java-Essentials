class StudentOver {
    String name;
    int age;

    // Constructor 1: No parameters (default values)
    StudentOver() {
        name = "Unknown";
        age = 0;
    }

    // Constructor 2: One parameter
    StudentOver(String n) {
        name = n;
        age = 18;  // default age
    }

    // Constructor 3: Two parameters
    StudentOver(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
public static void main(String[] args) {
    StudentOver s1 = new StudentOver();            //default constructor
    StudentOver s2 = new StudentOver("Alex");      //one-parameter constructor
    StudentOver s3 = new StudentOver("John", 22);  //two-parameter constructor

    s1.display();
    System.out.println();

    s2.display();
    System.out.println();

    s3.display();
    }
}

