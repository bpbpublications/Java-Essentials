class MyThread extends Thread {
public void run() {
// Code to be executed in the new thread
System.out.println("Thread is running...");
}
}
public class TestThread {
public static void main(String[] args) {
MyThread t1 = new MyThread(); // Creating thread
t1.start(); // Starting thread
}
}