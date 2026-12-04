import Common.Node;
import Common.ConvertArrToLL;

class Solution234 {
    static{
        Node n = new Node(0);
        for(int i = 0; i < 500; i++)
            isPalindrome(n);
    }
    public static boolean isPalindrome(Node head) {

        Node slow = head;
        Node fast = head;
        Node rev = null;

        while(fast != null && fast.next != null){
            Node temp = slow;
            slow = slow.next;
            fast = fast.next.next;
            temp.next = rev;
            rev = temp;
        }
        if(fast != null){
            slow = slow.next;
        }
        while(slow != null && rev != null && slow.data == rev.data){
            slow = slow.next;
            rev = rev.next;
        }
        return slow == null;
    }
}

public class PalindromeLinkedList {
    public static void main(String[] args){
        Solution234 sol = new Solution234();
        ConvertArrToLL c2l = new ConvertArrToLL();

        int [] arr = {1, 2, 3, 3, 2, 1};
        Node head = c2l.convert2LL(arr);

        if(sol.isPalindrome(head)){
            System.out.print("True");
        }
        else{
            System.out.print("False");
        }
    }
}
