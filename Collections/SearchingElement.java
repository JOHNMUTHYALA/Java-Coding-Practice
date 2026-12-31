import java.util.ArrayList;
import java.util.Collections;

public class SearchingElement{
    public static void main(String[] args){
        ArrayList<String> list=new ArrayList<>();
        list.add("apple");
        list.add("bananna");
        Collections.addAll(list,"mango","grapes");
        System.out.println("after adding "+list);
        if(list.contains("bananna")){
            System.out.println("bananna is present in the list");
        }
    }
}
