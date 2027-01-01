public class SkipChar{
    public static void main(String[] args){
        String str1="bacdacad";
        String str2="";
        for(int i=0;i<str1.length();i++){
            if(str1.charAt(i)=='a'){
                continue;
            }
            else{
                str2=str2+str1.charAt(i);
            }
        }
        System.out.println(str2);

    }

}
