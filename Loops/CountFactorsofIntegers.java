import java.util.Scanner;

public class CountFactorsofIntegers {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int count=0;
        System.out.println("Enter an integer");
        int num=sc.nextInt();
        for(int i=1;i<=num;i++){
            if(num%i==0) {
                count++;
            }
        }
         System.out.println(count);

    }
}
