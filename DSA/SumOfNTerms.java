public class SumOfNTerms {
    public static int sum(int n){
        if(n==1){
            return 1;
        }
        else
            return n+sum(n-1);
    }
    public static void main(String[] args){
        int n=10;
        System.out.println(sum(n));
    }
}
/*
public class SumOfNTerms {
    public static int sum(int n){
        return n*(n+1)/2;
    }
    public static void main(String[] args){
        int n=5;
        System.out.println(sum(n));

    }

}
 */
