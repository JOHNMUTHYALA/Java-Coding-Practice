import java.util.*;

public class VariableArguments {
    public static void Names(String...n){
        for(String i:n){
            System.out.println(i);
        }
    }
    public static void main(String[] args){
        VariableArguments.Names("john","raju");
        VariableArguments.Names("john","raju","mahi");


    }

}
