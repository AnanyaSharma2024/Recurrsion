public class fact_HeadRecurrsion {
    public static void main(String[] args) {
        int number = 5; // Example number to calculate factorial
        System.out.println(factorial(number));
    }
    public static int factorial(int n){
        // Base case
        if(n == 1){
            return 1;
        }
        //int factAns = factorial(n - 1);


        //HEAD RECURSION
        return factorial(n - 1) * n;
    }
}