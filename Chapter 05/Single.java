// Parent class
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// Child class
class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}

// Main class to run the program
public class Single {
    public static void main(String[] args) {
        Dog d = new Dog();    // Create object of child class
        d.eat();              // Inherited method from Animal
        d.bark();             // Child class method
    }
}