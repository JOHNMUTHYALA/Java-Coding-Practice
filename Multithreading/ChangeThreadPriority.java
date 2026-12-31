public class ChangeThreadPriority {
    public static void main(String[] args) {
        Thread t = Thread.currentThread();
        System.out.println(t);
        t.setPriority(10);
        System.out.println(t);
    }

}
