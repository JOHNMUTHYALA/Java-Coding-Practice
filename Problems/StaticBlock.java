public class StaticBlock {

    public static void main(String[] args){
        System.out.println("Main block");
         sum(4,5);
     }
    public static void sum(int a ,int b){
       int  sum1=a+b;
       System.out.println(sum1);
    }

    static {
        System.out.println("static block");
    }
}
