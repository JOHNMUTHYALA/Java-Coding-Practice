class myThreads implements Runnable{
    public void run(){
        System.out.println("child is running");
    }
}
public class Demo2 {
    public static void main(String[] args){
        myThreads obj=new myThreads();
        Thread t=new Thread(obj);
        t.run();
        System.out.println("main thread");
    }
}
//run method
