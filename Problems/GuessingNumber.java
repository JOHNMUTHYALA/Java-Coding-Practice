public class GuessingNumber {
   public static void guessnumber(){
       Scanner sc=new Scanner(System.in);
       Random rand=new Random();
       int number=rand.nextInt(100)+1;
       int k=5;
      // System.out.println(number);
       System.out.println("A random is is generated");
       System.out.println("you hava a "+k+" chances to guess the number");

       for(int i=1;i<=k;i++){
           System.out.println("Enter guess number");
           int guess=sc.nextInt();
           if(guess==number){
               System.out.println("Congratulations!you Guessed the right number");
               sc.close();
               return;
           } else if (number>guess) {
               System.out.println(" The number is greater than "+ guess);

           }
           else{
                       System.out.println(" The number is less than "+ guess);
               }
       }
       System.out.println("Oops!your chanceses are over.The number is "+number);
       sc.close();
   }
   public static void main(String[] args){
       guessnumber();

   }
}
