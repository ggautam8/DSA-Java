package Recursion;
import java.util.Stack;

class Solution5{
    public void reverseStack(Stack<Integer> st){

        if(st.isEmpty()){
            return;
        }

        int top = st.pop();
        reverseStack(st);
        insert(st, top);
    }

    public void insert(Stack<Integer> st, int top){

        if(st.isEmpty()){
            st.push(top);
            return;
        }

        int ele = st.pop();
        insert(st, top);

        st.push(ele);
    }
}

public class ReverseStack {
    public static void main(String[] args) {
        Solution5 sol = new Solution5();

        Stack<Integer> st = new Stack<>();

        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);

        sol.reverseStack(st);

        System.out.print("Reversed Stack : " + st);
    }
}
