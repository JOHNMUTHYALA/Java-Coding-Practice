import java.util.Scanner;

public class UserInput {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        String name=input.nextLine();
        System.out.println("ENTER NAME");
        System.out.println(name);
        int age=input.nextInt();
        System.out.println("Enter age");
        System.out.println(age);


    }
}
