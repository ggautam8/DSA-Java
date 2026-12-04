package Recursion;
import java.util.*;


class Solution2{
    public List<String> generateParenthesis(int n){

        List<String> ans = new ArrayList<>();
        generate("", 0, 0, n, ans);

        return ans;
    }

    public void generate(String s, int open, int close, int n, List<String> ans){

        if(s.length() == 2 * n){
            ans.add(s);
            return;
        }

        if(open < n){
            generate(s + "(", open + 1, close, n, ans);
        }

        if(close < open){
            generate(s + ")", open, close + 1, n, ans);
        }
    }
}

public class GenerateParentheses {
    public static void main(String[] args) {
        Solution2 sol = new Solution2();

        System.out.print(sol.generateParenthesis(3));
    }
}
