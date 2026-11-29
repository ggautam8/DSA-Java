package LinkedList;

import java.util.*;

class Node8{
    int data;
    Node8 next;

    Node8(int data1){
        data = data1;
        next = null;
    }
}

class Solution6LL{
    public Node8 convert2LL(int[] arr){
        Node8 head = new Node8(arr[0]);
        Node8 mover = head;

        for(int i = 1; i < arr.length; i++){
            Node8 temp = new Node8(arr[i]);
            mover.next = temp;
            mover = temp;
        }

        return head;
    }

    public void searchPrint(Node8 head, int x){
        Node8 temp = head;

        while(temp != null){
            if(temp.data == x){
                System.out.print("True");
                return;
            }
            temp = temp.next;
        }
        System.out.print("False");
    }
}

public class SearchInLL {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Solution6LL sol = new Solution6LL();

        int[] arr = {2, 4, 6, 8, 10};

        System.out.print("Enter any value to be searched: ");
        int x = sc.nextInt();

        Node8 head = sol.convert2LL(arr);
        sol.searchPrint(head, x);
    }
}
