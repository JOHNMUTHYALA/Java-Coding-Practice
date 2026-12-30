import java.util.Scanner;

public class CountDivisiblesInRange {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter staring range");
        int start=sc.nextInt();
        System.out.println("Enter ending range");
        int end=sc.nextInt();
        System.out.println("Enter  divisible number with the range");
        int num=sc.nextInt();
        for(int i=start;i<=end;i++){
            if(num%i==0){
                System.out.println(num);
            }
        }
    }
}
