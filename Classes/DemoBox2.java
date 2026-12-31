class Box2 {
        double weight;
        double height;
        double depth;
    }
   public class DemoBox2 {
        public static void main(String[] args){
            Box2 mybox=new Box2();
            Box2 mybox2=new Box2();
            mybox.weight=10;
            mybox.height=20;
            mybox.depth=30;
            double val=mybox.weight*mybox.height*mybox.depth;
            System.out.println(val);
            mybox2.weight=40;
            mybox2.height=50;
            mybox2.depth=60;
             val=mybox2.weight*mybox2.height*mybox2.depth;
            System.out.println(val);
        }
    }

