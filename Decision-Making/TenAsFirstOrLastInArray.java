import java.util.Scanner;

public class TenAsFirstOrLastInArray {
    public static void  main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] arr={5,20,30,40,50,10};

        int first=arr[0];
        int last=arr[arr.length-1];
        if(first==10||last==10){
            System.out.println("true");
        }
        else{
            System.out.println("False");
        }
    }
}
