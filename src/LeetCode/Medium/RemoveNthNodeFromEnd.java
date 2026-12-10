import Common.Node;
import Common.ConvertArrToLL;

class Solution19{
    public Node removeNthFromEnd(Node head, int n){
        Node dummy = new Node(0, head);

        Node slow = dummy;
        Node fast = dummy;

        for(int i = 0; i <= n; i++){
            fast = fast.next;
        }
        while(fast != null){
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;

        return dummy.next;
    }
}

public class RemoveNthNodeFromEnd {
    public static void main(String[] args){
        ConvertArrToLL c2l = new ConvertArrToLL();
        Solution19 sol = new Solution19();

        int[] arr = { 23, 12, 45, 67, 98, 7, 10};
        Node head = c2l.convert2LL(arr);
        head = sol.removeNthFromEnd(head, 7);

        while(head != null){
            System.out.print(head.data + " ");
            head = head.next;
        }
    }
}
