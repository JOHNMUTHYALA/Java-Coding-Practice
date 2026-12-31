import java.util.ArrayList;
import java.util.Collections;

public class UpdatingExample{
    public static void main(String[] args){
        ArrayList<String> list=new ArrayList<>();
        list.add("apple");
        list.add("bananna");
        Collections.addAll(list,"mango","grapes");
        System.out.println("after adding "+list);
        list.set(0,"orange");
        System.out.println("after updating "+list);

    }
}
