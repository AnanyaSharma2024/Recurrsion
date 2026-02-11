public class permutation {
    public static void main(String[] args) {
        String ques = "abc";
        permute(ques, "");
    }

    public static void permute(String ques, String ans) {
        if (ques.length() == 0) {
            System.out.println(ans);
            return;
        }

        for (int i = 0; i < ques.length(); i++) {
            char ch = ques.charAt(i);
            String res = ques.substring(0, i) + ques.substring(i + 1);
            permute(res, ans + ch);
        }
    }
}