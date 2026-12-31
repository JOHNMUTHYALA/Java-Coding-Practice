import java.util.Scanner;

public class Sum {
public static void main(String[] args){
    sum1();
    /* ans=sum1()
      sytem.out.println(ans);
     */

}
static void sum1(){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number-1");
    int num1=sc.nextInt();
    System.out.println("Enter number-2");
    int num2=sc.nextInt();
    int sum=num1+num2;
    System.out.println("sum "+ sum);
    }
}
/*  static int sum1(){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number-1");
    int num1=sc.nextInt();
    System.out.println("Enter number-2");
    int num2=sc.nextInt();
    int sum=num1+num2;
    return sum;
    --after this no statements will be executed
 */


