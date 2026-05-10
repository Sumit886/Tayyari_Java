////traversing linked list with head node
//
//package LinkedList;
//
//public class DisplaylinkedList {
//    public static void display( Node head){
//        Node temp=head;
//
//          while(temp!=null) {
//              System.out.print(temp.val + " ");
//              temp = temp.next;
//          }
//              System.out.println();
//
//    }
//
//    public static void displayRec( Node head){
//        if(head==null)return;
//
//        System.out.print(head.val + " ");
//         displayRec(head.next);
//
//    }
//    public static void main(String[] args) {
//     Node a =new Node(10);
//     Node b =new Node(20);
//     Node c =new Node(30);
//     Node d =new Node(40);
//     a.next=b;
//     b.next=c;
//     c.next=d;
//     d.next=null;
//     display(a);
//        displayRec(a);
//
//    }
//}
