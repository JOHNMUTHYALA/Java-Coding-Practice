import java.util.*;

public class StreamsInJava {
    public static void main(String[] args){
        List<Integer> marks=Arrays.asList(40,24,65,47,83);
        marks.stream()
                .filter(mark->mark>=45)
                .forEach(System.out::println);



    }
}
