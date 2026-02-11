public class charIsPresent {
    public static void main(String[] args) {
        String str = "hello world";
        char target = 'a';
        int i = 2;
        System.out.println(isCharPresent(str, target, i));
    }
    public static boolean isCharPresent(String str, char ch, int idx) {
       for(int i = idx ; i < str.length() ; i++){
           if(str.charAt(i) == ch){
               return true;
           }
       }       
       return false;
    }
}
