public class CountOfZeros {
    static int count = 0;
    static void main(String[] args) {
        zeros(102030);
      System.out.println(count);
    }
    public static void zeros(int n) {
        if (n == 0) {
            return;
        }
        if (n % 10 == 0) {
            count++;
        }
        zeros(n/10);
    }
}
