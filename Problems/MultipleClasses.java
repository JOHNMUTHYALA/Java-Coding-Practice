public class MultipleClasses {
    static class Mobile{
        Mobile(){
            System.out.println("This is a mobile class");
        }
        void mobile_type(){
            System.out.println("Type of mobile is VIVO");
        }
    }
    class Computer{
        Computer(){
            System.out.println("This is computer class");
        }
        void computer_type(){
            System.out.println("Type of computer is ASUS");
        }
    }
    public static void main(String[] args){
        MultipleClasses obj=new MultipleClasses();
        Computer com=obj.new Computer();
        com.computer_type();
        Mobile mob=new Mobile();
        mob.mobile_type();

    }
}
