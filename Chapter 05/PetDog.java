// Parent interface
interface Animal {
    void eat();
}

// Child interface extending parent
interface Dog extends Animal {
    void bark();
}

// Class implementing the extended interface
class PetDog implements Dog {
    public void eat() {
        System.out.println("Dog is eating.");
    }

    public void bark() {
        System.out.println("Dog is barking.");
    }

    public static void main(String[] args) {
        PetDog dog = new PetDog();
        dog.eat();
        dog.bark();
    }
}