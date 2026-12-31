class CookingTaskk implements Runnable{
    private String task;
    CookingTaskk(String task){
        this.task=task;
    }
    public void run(){
        System.out.println(task+" is being preparing by"+Thread.currentThread().getName());
    }
}
public class Restrurant2 {
    public static void main(String[] args) {
        CookingTaskk task=new CookingTaskk("pasta");
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(new CookingTaskk("salad"));
        Thread t3 = new Thread(new CookingTaskk("Dessert"));
        Thread t4 = new Thread(new CookingTaskk("Rice"));

        t1.start();
        t2.start();
        t3.start();
        t4.start();

    }
}
