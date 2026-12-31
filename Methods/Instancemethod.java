public class Instancemethod {
    String name="john";
    void instance(){
        System.out.println(name);
    }
    public static void main(String[] args){
        Instancemethod i=new Instancemethod();
        i.instance();
    }
}
