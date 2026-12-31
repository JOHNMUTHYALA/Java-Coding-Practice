import java.util.ArrayList;
 import java.util.Collections;

public class SortingExample {
    public static void main(String[] args){
        ArrayList<String> list=new ArrayList<>();
        list.add("apple");
        list.add("bananna");
        Collections.addAll(list,"mango","grapes");
        System.out.println("after adding "+list);
        Collections.sort(list);
        System.out.println("after sorting "+list);

    }
}
