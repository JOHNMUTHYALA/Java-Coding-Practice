import java.util.Scanner;

public class Method {
   public static void main(String[] args) {
       sum();
       sum();
    }
   static void sum(){
       Scanner sc=new Scanner(System.in);
      int  a=sc.nextInt();
      int  b=sc.nextInt();
        System.out.println("sum"+(a+b));
    }

}
