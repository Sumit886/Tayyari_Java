package BinaryTree;
import java.util.*;
import java.util.LinkedList;
import java.util.Collections;
import java.util.Queue;

class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val=val;
    }
}
class Pair{
    Node node;
    int level;
    Pair(Node node,int level){
        this.node=node;
    }
}


public class BasicImplementAndSizeCalculates {
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);
        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;
//        display(a);
//       System.out.println();
//        System.out.print(sizeofnodes(a));
//        System.out.println();
//        System.out.print(sumofnodes(a));
//        System.out.println();
//        System.out.print(productofnodes(a));
//        System.out.println();
//        System.out.print(maxofBT(a));
//        System.out.println();
//        System.out.print(minofBT(a));
//        System.out.println();
//        System.out.print(levelsofBT(a));
//        System.out.println();
//        LevelsOrderLineWisePrint(a);
        System.out.println(levels(a));
        for(int i=0;i<levels(a);i++) {
            PrintValueOfKthLevel(a, 0, i);
     System.out.println();
        }
    }

    private static int  levels(Node root){
        if (root == null) return 0;
        return 1+Math.max(levels(root.left),levels(root.right));
    }
    private static void display(Node root) {
        if (root == null) return;
        System.out.print(root.val + " ");
        display(root.left);
        display(root.right);
    }

    private static int sizeofnodes(Node root) {
        if (root == null) return 0;
        int leftside = sizeofnodes(root.left);
        int rightside = sizeofnodes(root.right);
        return 1 + leftside + rightside;

    }

    private static int sumofnodes(Node root) {
        if (root == null) return 0;
        int sum = root.val + sumofnodes(root.left) + sumofnodes(root.right);
        return sum;

    }

    private static int productofnodes(Node root) {
        if (root == null) return 1;
        int mul = root.val * productofnodes(root.left) * productofnodes(root.right);
        return mul;

    }

    private static int maxofBT(Node root) {
        if (root == null) return Integer.MIN_VALUE;
        int leftside = maxofBT(root.left);
        int rightside = maxofBT(root.right);
        int maxinbranches = Math.max(leftside, rightside);
        int totalmax = Math.max(maxinbranches, root.val);
        return totalmax;
    }

    private static int minofBT(Node root) {
        if (root == null) return Integer.MAX_VALUE;
        int leftside = minofBT(root.left);
        int rightside = minofBT(root.right);
        int mininbranches = Math.min(leftside, rightside);
        int totalmin = Math.min(mininbranches, root.val);
        return totalmin;
    }

    private static int levelsofBT(Node root) {
        if (root == null) return 0;
        int leftside = levelsofBT(root.left);
        int rightside = levelsofBT(root.right);
        int Maxheight = Math.max(leftside, rightside);
        return 1 + Maxheight;
    }

//    private static void LevelsOrderLineWisePrint(Node root) {
//        Queue<Pair> q = new LinkedList<>();
//        int currlevel = 0;
//        q.add(new Pair(root, 0));
//        while (q.size() > 0) {
//            Pair front = q.remove();
//            if (front.level != currlevel) {
//                currlevel = front.level;
//
//                System.out.println();
//            }
//
//            System.out.print(front.node.val + " ");
//            if (front.node.left != null) q.add(new Pair(front.node.left, front.level + 1));
//            if (front.node.right != null) q.add(new Pair(front.node.right, front.level + 1));
//        }
//        System.out.println();
//    }
private static void LevelsOrderLineWisePrint(Node root) {
    Queue<Node> q = new LinkedList<>();
    q.add(root);             //easiest way chatgpt

    while (!q.isEmpty()) {
        int size = q.size();   // 🔥 current level size

        for (int i = 0; i < size; i++) {
            Node front = q.remove();
            System.out.print(front.val + " ");

            if (front.left != null) q.add(front.left);
            if (front.right != null) q.add(front.right);
        }

        System.out.println();  // 🔥 level complete
    }
}

    private static void PrintValueOfKthLevel(Node root,int level,int k){
        if(root==null)return;
        if(level==k)System.out.print(root.val+" ");
        PrintValueOfKthLevel(root.left,level+1, k);
        PrintValueOfKthLevel(root.right,level+1, k);

    }

}


