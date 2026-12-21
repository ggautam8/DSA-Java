package Strings;

class Solution2{
    public String reverseWords(String s){
        StringBuilder res = new StringBuilder();

        int i = s.length() - 1;
        while(i >= 0){
            while(i >= 0 && s.charAt(i) == ' '){
                i--;
            }
            if(i < 0){
                break;
            }

            int end = i;
            while(i >= 0 && s.charAt(i)!= ' '){
                i--;
            }

            String word = s.substring(i + 1, end + 1);

            if(!res.isEmpty()){
                res.append(" ");
            }
            res.append(word);
        }

        return res.toString();
    }
}
public class ReverseWordsInAString {
    public static void main(String[] args) {
        Solution2 sol = new Solution2();

        String s = "the sky is blue";
        System.out.print(sol.reverseWords(s));
    }
}
