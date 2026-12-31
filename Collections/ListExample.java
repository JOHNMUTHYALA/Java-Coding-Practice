import java.util.ArrayList;
import java.util.Collections;
import java.util.*;

public class ListExample {
    public static void main(String[] args){
        List<String> list=new ArrayList<>();
        list.add("apple");
        list.add("bananna");
        Collections.addAll(list,"mango","grapes");
        System.out.println("after adding "+list);
        list.remove("apple");
        System.out.println("after removing "+list);


    }
}
