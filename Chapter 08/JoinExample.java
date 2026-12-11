class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Child Thread: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Child thread interrupted.");
            }
        }
    }
}

public class JoinExample {
    public static void main(String[] args) {
        MyThread t = new MyThread();
        t.start();

        try {
            t.join(); // main thread waits until t finishes
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("Main thread resumes after child thread ends.");
    }
}