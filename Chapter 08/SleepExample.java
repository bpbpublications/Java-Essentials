public class SleepExample {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Printing message " + i);

            try {
                Thread.sleep(1000);  // Suspend for 1 second 
            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted.");
            }
        }
    }
}