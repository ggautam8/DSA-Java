package Strings;

import java.util.Stack;

class Solution15{
    public int minAddToMakeValid(String s){
        Stack<Character> st = new Stack<>();

        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '('){
                st.push(s.charAt(i));
            }
            else{
                if(!st.isEmpty() && st.peek() == '('){
                   st.pop();
                }
                else{
                    st.push(s.charAt(i));
                }
            }
        }

        return st.size();
    }
}
public class MinimumAddToMakeParenthesesValid {
    public static void main(String[] args) {
        Solution15 sol = new Solution15();

        String s = ")))(((";
        System.out.print(sol.minAddToMakeValid(s));
    }
}
