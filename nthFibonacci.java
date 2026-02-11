package Recurrsion;

public class nthFibonacci {
    public static void main(String[] args) {
        int n = 7; // Example: Find the 7th Fibonacci number
        int result = fib(n);
        System.out.println(result);
    }
    public static int fib(int n){
        if(n == 0 || n == 1){
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }
}
