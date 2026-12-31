class CookingTask extends Thread{
    private String task;
    CookingTask(String task){
        this.task=task;
    }
    public void run(){
        System.out.println(task+" is being preparing by"+Thread.currentThread().getName());
    }
}
public class Restrurant {
    public static void main(String[] args){
        Thread t1=new CookingTask("pasta");
        Thread t2=new CookingTask("salad");
        Thread t3=new CookingTask("dessert");
        Thread t4=new CookingTask("rice");
        t1.start();
        t2.start();
        t3.start();
        t4.start();

    }

}
