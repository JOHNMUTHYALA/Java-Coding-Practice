import java.util.Scanner;

public class SecondsToTime {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter seconds");
        int sec=sc.nextInt();
        int mod1=sec%3600;
        int mod2=mod1%60;
        System.out.println(sec/3600+":"+mod1/60+":"+mod2);
    }
}
