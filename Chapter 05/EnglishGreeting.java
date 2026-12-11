// Define the interface
interface Greeting {
    void sayHello();  // method declaration
}

// Class implementing the interface
class EnglishGreeting implements Greeting {
    public void sayHello() {
        System.out.println("Hello! Welcome to Java programming.");
    }

    public static void main(String[] args) {
        EnglishGreeting greeting = new EnglishGreeting();
        greeting.sayHello();  // calling method via object
    }
}