public class Factoriall {
    public static void main(String[] args){
       int ans=fact(5);
        System.out.println(ans);

    }
    static int fact(int n){
        int sum;
        if(n==1){
            return 1;
        }
         return n*fact(n-1);

    }
}
