class MessageBox {
    private String message;
    private boolean hasMessage = false;

    // Method for producer thread to put a message
    public synchronized void put(String msg) {
        while (hasMessage) {
            try {
                wait(); // Wait if message already exists
            } catch (InterruptedException e) {
                System.out.println("Interrupted during put");
            }
        }
        message = msg;
        hasMessage = true;
        System.out.println("Produced: " + msg);
        notify(); // Notify consumer
    }

    // Method for consumer thread to get a message
    public synchronized void get() {
        while (!hasMessage) {
            try {
                wait(); // Wait if no message available
            } catch (InterruptedException e) {
                System.out.println("Interrupted during get");
            }
        }
        System.out.println("Consumed: " + message);
        hasMessage = false;
        notify(); // Notify producer
    }
}

// Producer thread
class Producer extends Thread {
    MessageBox box;
    Producer(MessageBox box) {
        this.box = box;
    }
    public void run() {
        box.put("Hello from Producer");
    }
}

// Consumer thread
class Consumer extends Thread {
    MessageBox box;
    Consumer(MessageBox box) {
        this.box = box;
    }
    public void run() {
        box.get();
    }
}

public class InterThreadDemo {
    public static void main(String[] args) {
        MessageBox box = new MessageBox();

        Producer p = new Producer(box);
        Consumer c = new Consumer(box);

        c.start(); // Start consumer first (will wait)
        p.start(); // Then start producer
    }
}