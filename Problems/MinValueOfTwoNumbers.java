import java.util.Scanner;

public class MinValueOfTwoNumbers {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println(" Enter x and y values");
        int x=sc.nextInt();
        int y=sc.nextInt();
        int result=(x<y)?x:y;
        System.out.println(result+" is a minimum value");
    }
}
