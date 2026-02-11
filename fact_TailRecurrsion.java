public class fact_TailRecurrsion {
    public static void main(String[] args) {
        int number = 5; 
        System.out.println(factorial(number, 1));
    }
    public static int factorial(int n, int ans){
        // Base case
        if(n == 1){
            return ans;
        }
        return factorial(n - 1, ans * n);
    }
}