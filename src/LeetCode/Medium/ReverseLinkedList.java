import Common.ConvertArrToLL;
import Common.Node;

class Solution206{
    public Node reverseLL(Node head){
        Node curr = head;
        Node prev = null;

        while(curr != null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}

public class ReverseLinkedList {
    public static void main(String[] args){
        Solution206 sol = new Solution206();
        ConvertArrToLL c2l = new ConvertArrToLL();

        int[] arr = { 1, 3, 2, 4};
        Node head = c2l.convert2LL(arr);

        head = sol.reverseLL(head);

        Node temp = head;
        while(temp != null){
            System.out.print(temp.data +  " ");
            temp = temp.next;
        }
    }
}
