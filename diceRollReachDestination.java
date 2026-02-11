public class diceRollReachDestination {
    public static void main(String[] args) {
        int n = 4; // Number of steps to reach destination
        printDiceRollCombinations(n, 0, "");
    }
    static void printDiceRollCombinations(int n, int curr, String ans){
        // Base case
        if(n == 0){
            System.out.println(ans);
            return;
        }
        if(curr > n){
            return;
        }
        //why six because dice has six faces but the answer options are 3 only 1 2 3 thats it then ?
        for(int i = 1; i <= 3; i++){
            printDiceRollCombinations(n - 1, curr + i, ans + i);
        }
    }
}
