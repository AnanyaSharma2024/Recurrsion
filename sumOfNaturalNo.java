public class sumOfNaturalNo {
    public static void main(String[] args) {
        int number = 5;
        System.out.println(sumOfNaturalNumbers(number));
    }
    public static int sumOfNaturalNumbers(int n){
        // Base case
        if(n == 1){
            return 1;
        }
        int sumAns = sumOfNaturalNumbers(n - 1);
        return sumAns + n;
    }
}
