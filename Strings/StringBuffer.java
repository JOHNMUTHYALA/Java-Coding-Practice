public class StringBuffer{
     public static void main(String[] args){
        StringBuilder s=new StringBuilder("Hello");
        s.append("World");
        System.out.println(s);
    }
}
/*
StringBuffer is also a mutable sequence of characters, similar to StringBuilder, but it is thread-safe and synchronized.

 */
