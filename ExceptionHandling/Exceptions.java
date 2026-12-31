public class Exceptions {
    public static void main(String[] args){
        int a,d;
        try{
            a=0;
            d=10/a;
            System.out.println("this will not be print");
        }
        catch(ArithmeticException e){
            System.out.println("division by zero");
        }
        finally {
            System.out.println("final block");
        }
    }
}
