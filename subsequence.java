public class subsequence {
    public static void main(String[] args) {
        String str = "abc";
        printSubsequences(str, "");
    }
    static void printSubsequences(String ques, String ans){
        // Base case
        if(ques.length() == 0){
            System.out.println(ans);
            return;
        }
        char ch = ques.charAt(0);
        printSubsequences(ques.substring(1), ans); // Include the character
        printSubsequences(ques.substring(1), ans + ch); // Exclude the character
    }
}
