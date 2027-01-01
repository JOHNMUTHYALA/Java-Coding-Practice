public class NumberExampleRecursion {
    public static void main(String[] args){
        number(1);

    }
    static void number(int n){
        if(n<=10){
        System.out.println(n);
        number(n+1);
    }}
}
