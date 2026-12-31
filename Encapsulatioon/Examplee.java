import java.util.*;

class  Examplee{
    private String name;
        public String getName(){
            return name;
        }
        public void setName(String name){
            this.name=name;
        }
}

public class Encapsulations {
    public static void main(String[] args){
        Examplee e=new Examplee();
        e.setName("John");
        System.out.println(" Name : "+e.getName());
    }
}
