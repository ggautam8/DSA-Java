package LinkedList;
import Common.Node;
import Common.ConvertArrToLL;

class Solution12LL{
    public Node reverse(Node head){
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

public class ReversingLL {
    public static void main(String[] args){
        Solution12LL sol = new Solution12LL();
        ConvertArrToLL c2l = new ConvertArrToLL();

        int[] arr = { 1, 3, 2, 4};
        Node head = c2l.convert2LL(arr);

        head = sol.reverse(head);

        Node temp = head;
        while(temp != null){
            System.out.print(temp.data +  " ");
            temp = temp.next;
        }
    }
}
