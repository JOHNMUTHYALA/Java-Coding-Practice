public class Encapsulation2 {
    private String name;
    private int roll_no;
    private float marks;
    public void setName(String name) {
        this.name = name;
    }
    public void setRoll_no(int roll_no) {
        this.roll_no = roll_no;
    }
    public void setMarks(float marks) {
        this.marks = marks;
    }
    public String getName() {
        return this.name;
    }
    public int getRoll_no() {
        return this.roll_no;
    }
    public float getMarks() {
        return this.marks;
    }
    public static void main(String[] args) {
        Encapsulation2 s1 = new Encapsulation2();
        s1.setName("John");
        s1.setRoll_no(14);
        s1.setMarks(80);
        System.out.println(s1.getName());
        System.out.println(s1.getRoll_no());
        System.out.println(s1.getMarks());
    }
