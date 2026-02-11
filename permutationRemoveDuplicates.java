public class permutationRemoveDuplicates {
    public static void main(String[] args) {
        String str = "aabc";
        permutations(str, "");
    }
    public static void permutations(String ques, String ans) {
        if (ans.isEmpty()) {
            System.out.println(ques);
            return;
        }
        for (int i = 0; i < ques.length(); i++) {
            char ch = ques.charAt(i);
            if(!is_present(ques, ch, i + 1)){
                String roq = ques.substring(0, i) + ques.substring(i + 1);
                permutations(roq, ans + ch);
            }
        }
    }
    public static boolean is_present(String str, char ch, int idx) {
        for (int i = idx; i < str.length(); i++) {
            if (str.charAt(i) == ch) {
                return true;
            }
        }
        return false;
    }
}
