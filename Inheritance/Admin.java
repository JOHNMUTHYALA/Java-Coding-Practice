public class Admin extends Developer {
    public static void main(String[] args) {
        Admin a=new Admin();
        a.read();
        a.write();
        a.manage();

         }
         public void manage(){
        System.out.println("manage code");
         }

}
/*
@read
@write
@admin
 */
