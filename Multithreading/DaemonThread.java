class MyDaemonThread extends Thread {
    public void run() {
        System.out.println(getName() + " is running as a daemon thread.");
    }
}

public class DaemonThread {
    public static void main(String[] args) throws InterruptedException {
        MyDaemonThread t1 = new MyDaemonThread();
        t1.setDaemon(true);
        t1.setName("Daemon-1");
        t1.start();
        Thread.sleep(100);
        System.out.println("Main thread ends.");
    }
}
