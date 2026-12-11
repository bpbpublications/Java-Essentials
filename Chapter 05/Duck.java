// First interface
interface Flyable {
    void fly();
}

// Second interface
interface Swimmable {
    void swim();
}

// Combined interface extending both
interface DuckActions extends Flyable, Swimmable {
    void quack();
}

// Implementing class
class Duck implements DuckActions {
    public void fly() {
        System.out.println("Duck is flying.");
    }

    public void swim() {
        System.out.println("Duck is swimming.");
    }

    public void quack() {
        System.out.println("Duck is quacking.");
    }

    public static void main(String[] args) {
        Duck d = new Duck();
        d.fly();
        d.swim();
        d.quack();
    }
}