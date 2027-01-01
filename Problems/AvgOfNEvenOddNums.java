public class AvgOfNEvenOddNums {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter n value");
        int n=sc.nextInt();
        int oddsum=0;
        int evensum=0;
        int evencount=0;
        int oddcount=0;
        for(int i=1;i<=n;i++){
            if(i%2==0){
                evensum=evensum+i;
                evencount++;
            }
            else{
                oddsum=oddsum+i;
                oddcount++;
            }
        }
        System.out.println("Average of even number is "+evensum/evencount);
        System.out.println("Average of odd number is "+oddsum/oddcount);


    }

}
