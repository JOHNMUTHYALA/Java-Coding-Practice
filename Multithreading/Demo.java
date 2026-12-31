class myThread extends Thread{
   public void run()
   {
        System.out.println("child is running");
    }
}
public class Demo {
    public static void main(String[] args){
        myThread t=new myThread();
        t.start();
        System.out.println("main thread");
    }
}
//start
