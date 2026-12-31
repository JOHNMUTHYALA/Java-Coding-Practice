import java.util.Scanner;

public class DecToBinary {
    public static  void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter  decimal number");
        int dec=sc.nextInt();
        int[] binary=new int[20];
        int i=0;
        while(dec>0){
            binary[i]=dec%2;
            dec=dec/2;
            i++;
        }
        for(int j=i-1;j>=0;j--){
            System.out.print(binary[j]);
        }
}}
