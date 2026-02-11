public class letterCombination {

    // class level keypad mapping
    static String[] key = {
        "", "", "abc", "def", "ghi",
        "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public static void main(String[] args) {
        keypaid("23", "");
    }

    public static void keypaid(String ques, String ans) {

        // base case
        if (ques.length() == 0) {
            System.out.println(ans);
            return;
        }

        char ch = ques.charAt(0);      // '2'
        String get = key[ch - '0'];    // "abc"

        for (int i = 0; i < get.length(); i++) {
            keypaid(ques.substring(1), ans + get.charAt(i));
        }
    }
}
