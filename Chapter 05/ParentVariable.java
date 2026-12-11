class Animal {
    String type = "Animal";
}

class Dog extends Animal {
    String type = "Dog";

    void printTypes() {
        System.out.println("Type from child class: " + type);
        System.out.println("Type from parent class: " + super.type);
    }
}

public class ParentVariable {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.printTypes();
    }
}