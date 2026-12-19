import Common.Node;
import Common.ConvertArrToLL;

class Solution328{
        public Node oddEvenList(Node head) {
            if(head == null || head.next == null){
                return head;
            }
            Node odd = head;
            Node even = head.next;
            Node evenHead = head.next;

            while(even != null && even.next != null ){
                odd.next = odd.next.next;
                odd = odd.next;
                even.next = even.next.next;
                even = even.next;
            }
            odd.next = evenHead;

            return head;
        }
}

public class OddEvenLinkedList {
    public static void main(String[] args){
        ConvertArrToLL c2l = new ConvertArrToLL();
        Solution328 sol = new Solution328();

        int[] arr = { 1, 2, 3, 4, 5};
        Node head = c2l.convert2LL(arr);
        head = sol.oddEvenList(head);

        while(head != null){
            System.out.print(head.data + " ");
            head = head.next;
        }
    }
}
