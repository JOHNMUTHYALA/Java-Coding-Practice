interface Outer {
    interface Inner {
        void show();
    }
}
class Check implements Outer.Inner{
   public void show(){
        System.out.println(" Nested interface in Interface");
    }
}
public class NestedInterfacee {
    public static void main(String[] args){
        Outer.Inner in=new Check();
        in.show();
    }
}
