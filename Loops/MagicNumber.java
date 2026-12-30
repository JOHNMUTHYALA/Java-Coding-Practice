public class MagicNumber {
    public static void main(String[] args){
        int n=1;
        int ans=0;
        int base=5;
        while(n>0){
            int last=n&1;
            n=n>>1;
            ans+=last*base;
            base=base*5;

        }
        System.out.println(ans);

    }
}
/*
001=5*1=5
010=0*(5*1)+1*(5*2)=25
011=1*(5*1)+1*(5*2)=30
 */
