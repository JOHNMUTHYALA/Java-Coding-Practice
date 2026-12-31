import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int reverse=num;
        int sum=0;
        while(num>0){
            int mod=num%10;
            sum=sum*10+mod;
            num=num/10;
        }
        if(reverse==sum){
            System.out.println("It is a palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
}
