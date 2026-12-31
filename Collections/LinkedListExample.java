import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

public class LinkedListExample {

    public static void main(String[] args){
        LinkedList<String> list=new LinkedList<>();
        list.add("apple");
        list.add("bananna");
        list.add(1,"orange");
        System.out.println("before update "+list);
        list.set(2,"papayya");
        System.out.println("after update "+list);
        Collections.addAll(list,"mango","grapes");
        System.out.println("after adding "+list);
        list.remove("apple");
        System.out.println("after removing "+list);


    }

}
