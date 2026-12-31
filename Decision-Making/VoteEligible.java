import java.util.Scanner;

public class VoteEligible {
    public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.println("enter your age");
            int age=sc.nextInt();
            if(age>=18) {

                System.out.println("Eligible for vote");

            }
            else {
                System.out.println("not eligible for vote");
            }
            // TODO Auto-generated method stub

        }

    }


