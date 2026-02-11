public class coinsTossHeadTailTotalCombinationsNoTwoHeadConsequentlyAllowed {
    public static void main(String[] args) {
        int n = 4; // Number of coin tosses
        printCoinTossCombinationsNoTwoHeadTogether(n, "");
    }
    static void printCoinTossCombinationsNoTwoHeadTogether(int n, String ans){
        // Base case
        if(n == 0){
            System.out.println(ans);
            return;
        }
        //remove combinations where two heads are together
        if(ans.length() == 0 || ans.charAt(ans.length() - 1) != 'H'){
            printCoinTossCombinationsNoTwoHeadTogether(n - 1, ans + "H"); // Include Head only
            return;
        } // Include Tail
        printCoinTossCombinationsNoTwoHeadTogether(n - 1, ans + "T"); // Include Tail
    }
}