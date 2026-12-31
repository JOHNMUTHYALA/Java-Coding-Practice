public class ChangingMainThreadName {
    public static void main(String[] args) {
        Thread t = Thread.currentThread();
        System.out.println(t);
        t.setName("firstThread");
        System.out.println(t);

    }
}
