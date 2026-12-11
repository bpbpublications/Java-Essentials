class Printer {
    void printMessage(String msg) {
        synchronized(this) {
            for (int i = 1; i <= 3; i++) {
                System.out.println(msg + " - " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("Interrupted");
                }
            }
        }
    }
}

class MyThreadA extends Thread {
    Printer p;
    MyThreadA(Printer p) {
        this.p = p;
    }
    public void run() {
        p.printMessage("Thread A");
    }
}

class MyThreadB extends Thread {
    Printer p;
    MyThreadB(Printer p) {
        this.p = p;
    }
    public void run() {
        p.printMessage("Thread B");
    }
}

public class SyncBlockDemo {
    public static void main(String[] args) {
        Printer p = new Printer();  // shared object
        MyThreadA t1 = new MyThreadA(p);
        MyThreadB t2 = new MyThreadB(p);

        t1.start();
        t2.start();
    }
}