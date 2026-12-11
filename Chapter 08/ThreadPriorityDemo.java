class MyThread1 extends Thread {
    public void run() {
        System.out.println("Thread 1 running");
    }
}

class MyThread2 extends Thread {
    public void run() {
        System.out.println("Thread 2 running");
    }
}

public class ThreadPriorityDemo {
    public static void main(String[] args) {
        MyThread1 t1 = new MyThread1();
        MyThread2 t2 = new MyThread2();

        t1.setPriority(Thread.MIN_PRIORITY);  // Priority 1
        t2.setPriority(Thread.MAX_PRIORITY);  // Priority 10

        System.out.println("Priority of t1: " + t1.getPriority());
        System.out.println("Priority of t2: " + t2.getPriority());

        t1.start();
        t2.start();
    }
}
