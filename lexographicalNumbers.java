public class lexographicalNumbers {
    public static void main(String[] args) {
        int n = 1000;
        lexographical(0, n);
    }
    public static void lexographical(int curr, int n) {
        if(curr > n){
            return;
        }
        System.out.println(curr);
        int i = 0;
        if(curr == 0) {
            i = 1;
        }
        for(; i <= 9; i++){
            lexographical(curr * 10 + i, n);
        }
    }
}
