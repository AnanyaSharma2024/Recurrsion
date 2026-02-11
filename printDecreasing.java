public class printDecreasing {
    public static void main(String[] args) {
        int number = 5; // Example number to calculate factorial
        printDecreasing(number);
    }
    public static void printDecreasing(int n){
        // Base case
        if(n == 0 ){
            return;
        }
        System.out.println(n);
        printDecreasing(n - 1);
    }
}
