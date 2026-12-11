class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Hello, I am a thread using Runnable interface.");
    }
}

public class SimpleRunnable {
 public static void main(String[] args) {
  MyRunnable runnable = new MyRunnable(); //Create a Runnable object
  Thread thread = new Thread(runnable); //Create a Thread with Runnable
  thread.start();                       //Start the Thread
    }
}