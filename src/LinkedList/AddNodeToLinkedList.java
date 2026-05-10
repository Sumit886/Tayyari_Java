////package LinkedList;
////import java.util.*;
////class Node{
////    int val;  //user defined data type
////    Node next;
////    Node(int val){
////        this.val=val;
////    }
////}
//// public class Linkedlists() {                //user defined data structure
////     Node head;
////     Node tail;
////     public void display() {
////         Node temp = head;
////         if (head == null) return;
////         else
////             while(temp!=null){
////                 System.out.print(temp.val+" ");
////                 temp=temp.next;
////
////         }
////         System.out.println();
////     }
////     class void  addAtLinkedlists(int val) {
////         Node temp = new Node(50);
////         if(tail==null)
////         head=tail=temp;
////         else
////         {
////             tail.next = temp;
////             tail = temp;
////         }
////     }
//// }
////public class AddNodeTolinkedList {
////    public static void main(String[] args) {
////        Linkedlists l3=new Linkedlists();
////        l3.addAtLinkedlists(10);l3.addAtLinkedlists(20);l3.addAtLinkedlists(30);l3.addAtLinkedlists(40);
////        l3.display();
////    }
////}
//package LinkedList;
//
//    Node(int val) {
//        this.val = val;
//        this.next = null;
//    }
//}
//
//class LinkedLists {                 //user defined data structure
//    Node head;
//    Node tail;
//
//    // add at end
//    public void addAtend(int val) {
//        Node temp = new Node(val);
//
//        if (tail == null) {
//            head = tail = temp;
//        } else {
//            tail.next = temp;
//            tail = temp;
//        }
//    }
//
//    // display
//    public void display() {
//        Node temp = head;
//        while (temp != null) {
//            System.out.print(temp.val + " ");
//            temp = temp.next;
//        }
//        System.out.println();
//    }
//
//    public void addAtstart(int val) {
//        Node temps = new Node(val);
//        temps.next = head;
//        head = temps;
//    }
//    private static void insertAtAnyPlace(int val,int idx) {
//        Node temp=head;
//        for(int i=head;i<idx;i++)
//            temp=temp.next;
//        Node t=new Node(40);
//        t.next=temp.next;
//        temp.next=t;
//
//
//
//
//    }
//}
//
//    public class AddNodeToLinkedList {
//        public static void main(String[] args) {
//            LinkedLists l3 = new LinkedLists();
//            int size;
//
//            l3.addAtend(10);
//            l3.addAtend(20);
//            l3.addAtend(30);
//            l3.addAtend(40);
//            l3.display();
//            l3.addAtstart(100);
//            l3.display();
//            insertAtAnyPlace(40,2);
//
//
//        }
//
//
//
//    }

