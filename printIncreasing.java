public class printIncreasing {
    public static void main(String[] args) {
        int number = 5; // Example number to calculate factorial
        printIncreasing(number);
    }
    public static void printIncreasing(int n){
        // Base case
        if(n == 0 ){
            return;
        }
        printIncreasing(n - 1);
        System.out.println(n);
    }
}