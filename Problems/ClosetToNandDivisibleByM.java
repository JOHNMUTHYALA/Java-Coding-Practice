public class ClosetToNandDivisibleByM {
    public static void main(String[] args){
        int m=-15;
        int n=6;
        if(m>0) {
            for (int i = m; i >= 1; i--) {
                if (i % n == 0) {
                    System.out.println(i);
                    break;
                }
            }
        }
        else{
            for (int j = m; j <= 0;j--) {
                if (j % n == 0) {
                    System.out.println(j);
                    break;
                }}
        }
    }
}
