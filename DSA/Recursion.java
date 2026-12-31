public class Recursion {
    public static int sum(int n){
        if(n==1){
            return 1;
        }
        return n+sum(n-1);
    }
    public static void main(String[] args){
        int n=5;
        System.out.println(sum(n));

    }
}

/*
public class Recursion {
    public static void main(String[] args){
        int n=5;
        int sum=0;
        while(n!=0){
           sum+=n;
           n--;
        }
        System.out.println(sum);
    }
}
 */
