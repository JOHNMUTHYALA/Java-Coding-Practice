import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
        fun(1,2,3,4,5,6,7,8);

    }
    static void fun(int...v){
        System.out.println(Arrays.toString(v));
    }
}

/* variable length argument
static void multiple(int a,int b,String...v){
v==must be at last;

 */
