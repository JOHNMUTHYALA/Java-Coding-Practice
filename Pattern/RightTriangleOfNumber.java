public class RightTriangleOfNumber {
    public static void main(String[] args){
        int rows=5;
        int columns=5;
        pattern1(rows,columns);

    }
    static void pattern1(int rows,int columns){
        for(int i=1;i<=rows;i++){
            for(int j=1;j<=columns;j++){
                if(i>=j){
                    System.out.print(j+" ");
                }
            }
            System.out.println();
        }
    }
}
/*
1
1 2
1 2 3
1 2 3 4
1 2 3 4 5

 */
