import java.util.ArrayList;

public class UnBoxing {
    public static void main(String[] args){
        char ch='a';
        Character c=ch;
        ArrayList<Integer> list=new ArrayList<>();
        list.add(25);
        int num=list.get(0);
        System.out.println(num);
    }
}

