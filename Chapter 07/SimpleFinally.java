public class SimpleFinally {
    public static void main(String[] args) {
        try {
            System.out.println("Inside try block.");
            int a = 10 / 2; // No error
            System.out.println("Result: " + a);
        } catch (ArithmeticException e) {
            System.out.println("Handled in catch: " + e.getMessage());
        } finally {
            System.out.println("This will always execute!");
        }
    }
} 