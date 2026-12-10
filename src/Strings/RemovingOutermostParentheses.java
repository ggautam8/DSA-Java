package Strings;

class Solution1{
    public String removeOuterParentheses(String s){
        StringBuilder res = new StringBuilder();
        int level = 0;

        for(char ch : s.toCharArray()){
            if(ch == '('){
                if(level > 0){
                    res.append(ch);
                }
                level++;
            }
            else if(ch == ')'){
                level--;
                if(level > 0){
                    res.append(ch);
                }
            }
        }
        return res.toString();
    }
}
public class RemovingOutermostParentheses {
    public static void main(String[] args) {
        Solution1 sol = new Solution1();

        String s = "(()())(())";
        String ans = sol.removeOuterParentheses(s);

        System.out.print("Result : " + ans);
    }
}

