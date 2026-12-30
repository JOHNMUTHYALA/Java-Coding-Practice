import java.util.Scanner;

public class ScannerInput {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter integer value");
        int a=sc.nextInt();
        System.out.println(a);
        System.out.println("Enter Double  value");
        Double d=sc.nextDouble();
        System.out.println(d);
        System.out.println("Enter single word");
        String c=sc.next();
        System.out.println(c);
        System.out.println("Enter sentence");
        String s=sc.nextLine();
        System.out.println(s);

    }
}
