class Animal {
    void display() {
        System.out.println("This is an animal");
    }
}

class Dog extends Animal {
    void display() {
        super.display();  // Calling parent class method
        System.out.println("This is a dog");
    }
}

public class ParentMethod {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.display();
    }
}