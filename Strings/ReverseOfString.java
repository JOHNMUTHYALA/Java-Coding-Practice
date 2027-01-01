public class ReverseOfString {
    public static void main(String[] args){
        String str1="John";
        String str2=" ";
        for(int i=str1.length()-1;i>=0;i--){
            char ch=str1.charAt(i);
            str2=str2+ch;

        }
        System.out.println(str2);
    }
}
