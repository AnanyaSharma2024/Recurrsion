public class coinsTossHeadTailTotalCombinations {
    public static void main(String[] args) {
        int n = 3; // Number of coin tosses
        printCoinTossCombinations(n, "");
    }
    static void printCoinTossCombinations(int n, String ans){
        // Base case
        if(n == 0){
            System.out.println(ans);
            return;
        }
        printCoinTossCombinations(n - 1, ans + "H"); // Include Head
        printCoinTossCombinations(n - 1, ans + "T"); // Include Tail
    }
}
