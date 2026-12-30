import java.util.Scanner;

public class CompareTwoNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value");
        int a = sc.nextInt();
        System.out.println("Enter b value");
        int b = sc.nextInt();
        if(a>b){
            System.out.println("a is  greater value");
        }
        else if (a<b) {
            System.out.println("b is greater value");

        }
        else{
            System.out.println("a and b are equal");
        }
    }
}
