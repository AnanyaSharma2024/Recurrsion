public class towerOfHanoi {
    public static void main(String[] args) {
        int n = 3;
        towerOfHanoi(n, "A", "B", "C");
    }
    public static void towerOfHanoi(int n, String src, String helper, String des) {
        if(n == 0){
            return;
        }
        towerOfHanoi(n - 1, src, des, helper);// src to helper using des 
        //isme  src se des pe move karna hai toh helper ko use karna hai
        System.out.println("Move " + n + "th disk from " + src + " to " + des);
        towerOfHanoi(n - 1, helper, src, des);// helper to des using src
        //isme helper se des pe move karna hai toh src ko use karna hai
    }
    
}
