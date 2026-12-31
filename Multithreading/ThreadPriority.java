class myThreadss extends Thread{
   public void run(){
       System.out.println(getName()+" is running with priority "+getPriority());
   }
}
public class ThreadPriority {
    public static void main(String[] args){
        myThreadss t1=new myThreadss();
        myThreadss t2=new myThreadss();
        t1.setName("MaxPriority");
        t2.setName("Minpriority");
        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        t1.start();
        t2.start();
     }
}
