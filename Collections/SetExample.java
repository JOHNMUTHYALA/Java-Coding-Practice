import java.util.Set;
import java.util.*;

public class SetExample {
    public static void main(String[] args){
        Set<String> s=new HashSet<>();
        System.out.println("set elements "+s);
        s.add("john");
        s.add("vijay");
        s.add("bhanu");
        s.add("mahi");
        System.out.println(s.contains("john"));
        System.out.println(s.contains("raju"));
        for(String str:s){
            System.out.print(str+" ,");
        }


    }
}
