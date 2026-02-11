public class factorial {
    public static void main(String[] args) {
        int number = 5; // Example number to calculate factorial
        System.out.println(factorial(number));
    }
    public static int factorial(int n){
        // Base case
        if(n == 0 ){
            return 1;
        }
        int f = factorial(n - 1);
        return f * n;
    }
}
