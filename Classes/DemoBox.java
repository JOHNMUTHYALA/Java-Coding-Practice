class Box {
    double weight;
    double height;
    double depth;
    void volume(){
        double val=weight*height*depth;
        System.out.println(val);
    }
}

class DemoBox {
    public static void main(String[] args){
        Box mybox=new Box();
        mybox.weight=10;
        mybox.height=20;
        mybox.depth=30;
        mybox.volume();
    }
}
