import java.util.Scanner;

public class GradeOfStudent {
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            int sum=0;
            for(int i=0;i<5;i++){
                int marks=sc.nextInt();
                if(marks<35){
                    System.out.println("Fail");
                    break;
                }
                else{
                    sum=sum+marks;
                }
            }

            float avg=sum/5;
            char Grade;
         if(avg>=90){
                System.out.println("Grade A");
                Grade='A';
            }
            else if(avg>=75){
                System.out.println("Grade B");
                Grade='B';
            }
            else if(avg>=60){
                System.out.println("Grade C");
                Grade='C';
            }
            else if(avg>=50){
                System.out.println("Grade D");
                Grade='D';
            }
            else{
                System.out.println("Grade F");
                Grade='F';
            }
            switch(Grade){
                case 'A':
                    System.out.println("Excellent");
                    break;
                case 'B':
                    System.out.println("Good");
                    break;
                case 'C':
                    System.out.println("Average");
                    break;
                case 'D':
                    System.out.println("below average");
                    break;
                case 'F':
                    System.out.println("need improvement");
                    break;
                default:
                    System.out.println("fail");
            }
        }
    }


