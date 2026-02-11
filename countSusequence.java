public class countSusequence {
    public static void main(String[] args) {
        String str = "abc";
        int count = printSubsequences(str, "");
        System.out.println("Total Subsequences: " + count);
    }
    //static int count = 0;
    static int printSubsequences(String str, String ans) {
        // Base case
        if (str.length() == 0) {
            System.out.println(ans + "");
            return 1;
        }
        char ch = str.charAt(0);
        // Include the first character
        int countIncluding = printSubsequences(str.substring(1), ans + ch);
        // Exclude the first character      
        int countExcluding = printSubsequences(str.substring(1), ans);
        return countIncluding + countExcluding;
    }
    // static void printSubsequences(String str, String ans) {
    //     // Base case
    //     if (str.length() == 0) {
    //         System.out.println(ans+"");
    //         count++;
    //         return;
    //     }
    //     char ch = str.charAt(0);
    //     // Include the first character
    //     printSubsequences(str.substring(1), ans + ch);
    //     // Exclude the first character      
    //     printSubsequences(str.substring(1), ans);
    // }
}
