import java.util.*;

public class ArmstrongOrNot {
    public static void main(String[] args) {
        int num = 407;
        int temp=num;
        int count = 0;
        double sum=0;
        while(num>0){
            num=num/10;
            count++;
        }
        num=temp;
        while(num>0){
            int rem=num%10;
            double val=Math.pow(rem,count);
            sum=sum+val;
            num=num/10;
        }
        num=temp;
        if(sum==num){
            System.out.println(num+" is armstrong number");
        }
        else{
            System.out.println(num+"  is not an armstrong number");
        }
    }

}
